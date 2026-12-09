package com.md.worksphere.warehouse.mapper;

import com.md.worksphere.warehouse.domain.Warehouse;
import com.md.worksphere.warehouse.dto.response.WarehouseResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface WarehouseMapper {

    @Mapping(target = "warehouseType", expression = "java(warehouse.getWarehouseType() != null ? warehouse.getWarehouseType().name() : null)")
    WarehouseResponse toResponse(Warehouse warehouse);
}
