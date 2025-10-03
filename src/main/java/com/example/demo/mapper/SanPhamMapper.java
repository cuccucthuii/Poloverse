package com.example.demo.mapper;

import com.example.demo.dto.SanPham.SanPhamRequest;
import com.example.demo.dto.SanPham.SanPhamResponse;
import com.example.demo.entity.SanPham;
import org.mapstruct.Mapper;

@Mapper(componentModel = "Spring")
public interface SanPhamMapper {
    SanPhamResponse toDTO(SanPham sanPham);

    SanPham toEntity(SanPhamRequest sanPhamRequest);
}
