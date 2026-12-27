package com.po.mappers;

import com.model.entity.Vendor;
import com.po.dtos.VendorDto;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VendorMapper {
    @Mapping(source = "id", target = "ID")
    @Mapping(source = "poItem", target = "PO_ITM")
    @Mapping(source = "addedAt", target = "ADDED_AT")
    @Mapping(source = "location", target = "LOC")
    @Mapping(source = "description", target = "DESC")
    @Mapping(source = "state", target = "STT")
    VendorDto toDto(Vendor vendor);

    @InheritInverseConfiguration
    Vendor toEntity(VendorDto vendorDto);

    List<Vendor> toEntityList(List<VendorDto> vendorDtos);
}
