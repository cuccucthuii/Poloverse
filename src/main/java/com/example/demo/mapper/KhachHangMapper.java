package com.example.demo.mapper;

import com.example.demo.dto.KhachHang.KhachHangRequest;
import com.example.demo.dto.KhachHang.KhachHangResponse;
import com.example.demo.entity.KhachHang;
import com.example.demo.entity.TaiKhoan;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring") // để Spring quản lí Bean
public interface KhachHangMapper {

    KhachHangMapper INSTANCE = Mappers.getMapper(KhachHangMapper.class);

    // Map tu DTO sang Entity
    @Mapping(source = "taiKhoan", target = "taiKhoan.id")
    KhachHang toEntity(KhachHangRequest khachHangRequest);

    // Map từ Entity sang DTO (ví dụ trả về API)
    @Mapping(source = "taiKhoan", target = "taiKhoan")
    KhachHangResponse toDto(KhachHang khachHang);

    // Convert từ id → entity
    default TaiKhoan map(Integer id) {
        if (id == null) return null;
        TaiKhoan tk = new TaiKhoan();
        tk.setId(id);
        return tk;
    }

    // Convert từ entity → id
    default Integer map(TaiKhoan taiKhoan) {
        return taiKhoan != null ? taiKhoan.getId() : null;
    }
}
