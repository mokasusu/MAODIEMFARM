package com.md.worksphere.materialreceiptdetail.mapper;

import com.md.worksphere.materialreceiptdetail.domain.MaterialReceiptDetail;
import com.md.worksphere.materialreceiptdetail.dto.request.CreateMaterialReceiptDetailRequest;
import com.md.worksphere.materialreceiptdetail.dto.request.UpdateMaterialReceiptDetailRequest;
import com.md.worksphere.materialreceiptdetail.dto.response.MaterialReceiptDetailResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface MaterialReceiptDetailMapper {

    MaterialReceiptDetail toEntity(CreateMaterialReceiptDetailRequest request);

    MaterialReceiptDetailResponse toResponse(MaterialReceiptDetail materialReceiptDetail);

    void updateEntityFromRequest(UpdateMaterialReceiptDetailRequest request, @MappingTarget MaterialReceiptDetail materialReceiptDetail);
}
