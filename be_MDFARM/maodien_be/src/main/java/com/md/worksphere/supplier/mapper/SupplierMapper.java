package com.md.worksphere.supplier.mapper;

import com.md.worksphere.supplier.domain.Supplier;
import com.md.worksphere.supplier.dto.response.SupplierResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface SupplierMapper {

    SupplierResponse toResponse(Supplier supplier);
}
