package com.md.worksphere.sale.mapper;

import com.md.worksphere.sale.domain.Sale;
import com.md.worksphere.sale.dto.response.SaleResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface SaleMapper {

    @Mapping(target = "customerId", source = "customer.id")
    @Mapping(target = "customerName", source = "customer.name")
    @Mapping(target = "pigId", source = "pig.id")
    @Mapping(target = "pigEarTag", source = "pig.earTag")
    @Mapping(target = "pigletHerdId", source = "pigletHerd.id")
    @Mapping(target = "pigletHerdName", source = "pigletHerd.herdName")
    SaleResponse toResponse(Sale sale);
}
