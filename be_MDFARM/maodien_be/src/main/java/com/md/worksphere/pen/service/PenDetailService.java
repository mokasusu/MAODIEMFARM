package com.md.worksphere.pen.service;

import com.md.worksphere.feedingration.domain.FeedingRation;
import com.md.worksphere.feedingration.repository.FeedingRationRepository;
import com.md.worksphere.pen.domain.Pen;
import com.md.worksphere.pen.dto.response.PenDetailResponse;
import com.md.worksphere.pen.dto.response.PenPigSummaryResponse;
import com.md.worksphere.pen.dto.response.PenPigletHerdSummaryResponse;
import com.md.worksphere.pen.repository.PenRepository;
import com.md.worksphere.penpig.domain.PenPig;
import com.md.worksphere.penpig.repository.PenPigRepository;
import com.md.worksphere.pig.domain.Pig;
import com.md.worksphere.pig.repository.PigRepository;
import com.md.worksphere.pigletherd.domain.PigletHerd;
import com.md.worksphere.pigletherd.repository.PigletHerdRepository;
import com.md.worksphere.shared.exception.PenNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PenDetailService {

    private final PenRepository penRepository;
    private final PenPigRepository penPigRepository;
    private final PigRepository pigRepository;
    private final PigletHerdRepository pigletHerdRepository;
    private final FeedingRationRepository feedingRationRepository;

    @Transactional(readOnly = true)
    public PenDetailResponse getDetail(UUID penId) {
        Pen pen = penRepository.findActiveById(penId)
                .orElseThrow(() -> PenNotFoundException.byId(penId.toString()));

        List<PenPig> currentAssignments = penPigRepository.findCurrentByPenId(penId);
        List<UUID> pigIds = currentAssignments.stream().map(PenPig::getPigId).distinct().toList();

        Map<UUID, Pig> pigMap = pigIds.isEmpty()
                ? Map.of()
                : pigRepository.findActiveByIds(pigIds).stream().collect(Collectors.toMap(Pig::getId, p -> p));

        List<PenPigSummaryResponse> pigs = new ArrayList<>();
        for (PenPig assignment : currentAssignments) {
            Pig pig = pigMap.get(assignment.getPigId());
            if (pig == null) {
                continue;
            }
            pigs.add(PenPigSummaryResponse.builder()
                    .pigId(pig.getId())
                    .earTag(pig.getEarTag())
                    .currentWeight(pig.getBirthWeight())
                    .type(pig.getType() != null ? pig.getType().name() : null)
                    .status(pig.getStatus() != null ? pig.getStatus().name() : null)
                    .build());
        }

        List<PigletHerd> herds = pigIds.isEmpty() ? List.of() : pigletHerdRepository.findActiveByMotherIds(pigIds);
        List<PenPigletHerdSummaryResponse> pigletHerds = herds.stream()
                .map(h -> PenPigletHerdSummaryResponse.builder()
                        .herdId(h.getId())
                        .herdName(h.getHerdName())
                        .quantity(h.getQuantity())
                        .averageBirthWeight(h.getAverageBirthWeight())
                        .build())
                .toList();

        int pigletCount = herds.stream().map(PigletHerd::getQuantity).filter(q -> q != null).mapToInt(Integer::intValue).sum();

        List<FeedingRation> latestRations = feedingRationRepository.findActiveByPenIdOrderByLatest(penId);
        Double latestAverageIntake = latestRations.isEmpty() ? null : latestRations.get(0).getAverageIntake();

        return PenDetailResponse.builder()
                .id(pen.getId())
                .name(pen.getName())
                .areaId(pen.getAreaId())
                .area(pen.getArea())
                .pigCount(pigs.size())
                .pigletCount(pigletCount)
                .latestAverageIntake(latestAverageIntake)
                .pigs(pigs)
                .pigletHerds(pigletHerds)
                .build();
    }
}
