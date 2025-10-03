package com.example.demo.mapper;

import com.example.demo.dto.ChiTietSanPham.CTSPRequest;
import com.example.demo.dto.ChiTietSanPham.CTSPResponse;
import com.example.demo.entity.ChiTietSanPham;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface CTSPMapper {

    @Mapping(source = "kichCo.tenSize", target = "tenSize")
    @Mapping(source = "mauSac.tenMau", target = "tenMau")
    @Mapping(source = "sanPham.tenSP", target = "tenSP")
    CTSPResponse toDTO(ChiTietSanPham chiTietSanPham);

//    ChiTietSanPham toEntity(CTSPRequest ctspRequest);
}
