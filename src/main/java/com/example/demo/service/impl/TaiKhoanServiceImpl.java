package com.example.demo.service.impl;

import com.example.demo.dto.auth.RegisterRequest;
import com.example.demo.dto.auth.RegisterResponse;
import com.example.demo.dto.auth.UserRequest;
import com.example.demo.dto.auth.UserResponse;
import com.example.demo.entity.KhachHang;
import com.example.demo.entity.TaiKhoan;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.KhachHangRepository;
import com.example.demo.repository.TaiKhoanRepository;
import com.example.demo.service.TaiKhoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaiKhoanServiceImpl implements TaiKhoanService {
    private  final TaiKhoanRepository taiKhoanRepository;
    private final KhachHangRepository khachHangRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public RegisterResponse register(RegisterRequest registerRequest) {
        if (taiKhoanRepository.existsByUsername(registerRequest.getUsername())){
            throw new RuntimeException("Username is exist");
        }
        if( khachHangRepository.existsByEmail(registerRequest.getEmail())){
            throw new RuntimeException("Email is exist");
        }


        // Manual mapping DTO -> Entity
        TaiKhoan taiKhoan = new TaiKhoan();
        taiKhoan.setUsername(registerRequest.getUsername());
        taiKhoan.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        taiKhoan.setRole(registerRequest.getRole());

        // Save vao DTB
        TaiKhoan save = taiKhoanRepository.save(taiKhoan);

        if( taiKhoan.getRole().equals("CUSTOMER") ){
            KhachHang khachHang = new KhachHang();
            khachHang.setHoTen(registerRequest.getUsername());
            khachHang.setEmail(registerRequest.getEmail());
            khachHang.setSoDienThoai(registerRequest.getSoDienThoai());
            khachHang.setDiaChi(registerRequest.getDiaChi());
            khachHang.setTrangThai("active");
            khachHang.setTaiKhoan(taiKhoan);
            save.setKhachHang(khachHang);
            khachHangRepository.save(khachHang);
        }

        // Manual mapping Entity -> DTO
        RegisterResponse response = new RegisterResponse();
        response.setEmail(save.getKhachHang() != null ? save.getKhachHang().getEmail() : null);
        response.setTrangThai(save.getKhachHang() != null ? save.getKhachHang().getTrangThai() : null);
        response.setCreatedAt(save.getCreatedAt());
        return response;
    }

    @Override
    public UserResponse updateUser(UserRequest userRequest, Integer id) {
        TaiKhoan taiKhoan = taiKhoanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Id user not found"));
        taiKhoan.setUsername(userRequest.getUsername());
        if (userRequest.getPassword() != null && !userRequest.getPassword().isBlank()) {
            taiKhoan.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        }

        TaiKhoan save = taiKhoanRepository.save(taiKhoan);

        // Manual mapping Entity -> DTO
        UserResponse response = new UserResponse();
        response.setId(save.getId());
        response.setUsername(save.getUsername());
        response.setPassword(save.getPassword());
        response.setRole(save.getRole());
        response.setCreatedAt(save.getCreatedAt());
        response.setUpdatedAt(save.getUpdatedAt());
        response.setIdKhachHang(save.getKhachHang() != null ? save.getKhachHang().getMaKH() : null);
        response.setHoTen(save.getKhachHang() != null ? save.getKhachHang().getHoTen() : null);
        return response;
    }

    @Override
    public UserResponse getTaiKhoanById(Integer id) {
        TaiKhoan taiKhoan = taiKhoanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Id user not found"));

        // Manual mapping Entity -> DTO
        UserResponse response = new UserResponse();
        response.setId(taiKhoan.getId());
        response.setUsername(taiKhoan.getUsername());
        response.setPassword(taiKhoan.getPassword());
        response.setRole(taiKhoan.getRole());
        response.setCreatedAt(taiKhoan.getCreatedAt());
        response.setUpdatedAt(taiKhoan.getUpdatedAt());
        response.setIdKhachHang(taiKhoan.getKhachHang() != null ? taiKhoan.getKhachHang().getMaKH() : null);
        response.setHoTen(taiKhoan.getKhachHang() != null ? taiKhoan.getKhachHang().getHoTen() : null);
        return response;
    }

}
