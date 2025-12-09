package com.jasamedika_test.hrapp.controller.auth;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jasamedika_test.hrapp.dto.auth.InitDataRequestDTO;
import com.jasamedika_test.hrapp.dto.common.ApiResponse;
import com.jasamedika_test.hrapp.service.auth.AuthService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/init-data")
    public ResponseEntity<ApiResponse<Object>> initData(@RequestBody InitDataRequestDTO request) {
        return authService.initData(request);
    }
}
