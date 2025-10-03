package com.example.demo.service.impl;

import com.example.demo.dto.auth.LoginRequest;
import com.example.demo.dto.auth.LoginResponse;
import com.example.demo.dto.auth.RefreshTokenRequest;
import com.example.demo.dto.auth.RefreshTokenResponse;
import com.example.demo.entity.TaiKhoan;
import com.example.demo.service.AuthenticationService;
import com.example.demo.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword());
        Authentication authentication = authenticationManager.authenticate(token);

//      Trả về token
        TaiKhoan taiKhoan = (TaiKhoan) authentication.getPrincipal();

        String accessToken = jwtService.generateAccessToken(taiKhoan);
        String refreshToken = jwtService.generateRefreshToken(taiKhoan);

        return LoginResponse.builder()
                .access_token(accessToken)
                .refresh_token(refreshToken)
                .build();
    }

    @Override
    public RefreshTokenResponse refreshToken(RefreshTokenRequest refreshTokenRequest) {
        String refreshToken = refreshTokenRequest.getRefreshToken();
        //validate token
        if (jwtService.validateToken(refreshToken)) {
            // Lấy Username từ refreshToken
            String username = jwtService.extractUsername(refreshToken);

            // Load lại user từ DB
            TaiKhoan taiKhoan = (TaiKhoan) userDetailsService.loadUserByUsername(username);

            // String lai access moi
            String newAccessToken = jwtService.generateAccessToken(taiKhoan);

            // Tra ve access moi + refresh token cu
            return RefreshTokenResponse.builder()
                    .accessToken(newAccessToken)
                    .refreshToken(refreshToken)
                    .build();
        }else  {
            throw new RuntimeException("Invalid token");
        }
    }
}
