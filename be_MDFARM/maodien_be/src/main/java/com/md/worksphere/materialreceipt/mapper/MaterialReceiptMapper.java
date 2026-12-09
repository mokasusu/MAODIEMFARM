package com.md.worksphere.materialreceipt.mapper;

import com.md.worksphere.materialreceipt.domain.MaterialReceipt;
import com.md.worksphere.materialreceipt.dto.request.CreateMaterialReceiptRequest;
import com.md.worksphere.materialreceipt.dto.request.UpdateMaterialReceiptRequest;
import com.md.worksphere.materialreceipt.dto.response.MaterialReceiptResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface MaterialReceiptMapper {

    MaterialReceipt toEntity(CreateMaterialReceiptRequest request);

    MaterialReceiptResponse toResponse(MaterialReceipt materialReceipt);

    void updateEntityFromRequest(UpdateMaterialReceiptRequest request, @MappingTarget MaterialReceipt materialReceipt);
}
