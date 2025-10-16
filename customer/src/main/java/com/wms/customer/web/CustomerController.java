package com.wms.customer.web;

import com.wms.customer.dto.request.*;
import com.wms.customer.dto.response.*;
import com.wms.customer.service.AuthService;
import com.wms.customer.service.KycService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Locale;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class CustomerController {
    private final AuthService authService;
    private final KycService kycService;
    private final MessageSource messageSource;

    @PostMapping("/v1/user/check-email")
    public ResponseEntity<ResponseWrapper<Map<String, Object>>> checkEmail(@RequestBody @Valid CheckEmailRequest req, Locale locale) {
        boolean exists = authService.checkEmail(req.getEmail());
        String msg = messageSource.getMessage("EMAIL_CHECKED", null, locale);
        return ResponseEntity.ok(ApiResponseUtil.success(Map.of("exists", exists), "EMAIL_CHECKED", msg));
    }

    @PostMapping("/v1/auth/register")
    public ResponseEntity<ResponseWrapper<RegisterResponse>> register(@RequestBody @Valid RegisterRequest req, Locale locale) {
        RegisterResponse res = authService.register(req);
        String msg = messageSource.getMessage("REGISTER_SUCCESS", null, locale);
        return ResponseEntity.ok(ApiResponseUtil.success(res, "REGISTER_SUCCESS", msg));
    }

    @PostMapping("/v1/auth/login")
    public ResponseEntity<ResponseWrapper<LoginResponse>> login(@RequestBody @Valid LoginRequest req, Locale locale) {
        LoginResponse res = authService.login(req);
        String msg = messageSource.getMessage("LOGIN_SUCCESS", null, locale);
        return ResponseEntity.ok(ApiResponseUtil.success(res, "LOGIN_SUCCESS", msg));
    }

    @PostMapping("/v1/auth/change-password")
    public ResponseEntity<ResponseWrapper<Void>> changePassword(@RequestHeader("X-User-Id") UUID userId, @RequestBody @Valid ChangePasswordRequest req, Locale locale) {
        authService.changePassword(userId, req);
        String msg = messageSource.getMessage("CHANGE_PASSWORD_SUCCESS", null, locale);
        return ResponseEntity.ok(ApiResponseUtil.success(null, "CHANGE_PASSWORD_SUCCESS", msg));
    }

    @GetMapping("/v1/kyc/status")
    public ResponseEntity<ResponseWrapper<KycResponse>> kycStatus(@RequestHeader("X-User-Id") UUID userId, Locale locale) {
        KycResponse res = kycService.getStatus(userId);
        String msg = messageSource.getMessage("EMAIL_CHECKED", null, locale);
        return ResponseEntity.ok(ApiResponseUtil.success(res, null, null));
    }

    @PostMapping("/v1/kyc")
    public ResponseEntity<ResponseWrapper<KycResponse>> kycSubmit(@RequestHeader("X-User-Id") UUID userId, @RequestBody @Valid KycRequest req, Locale locale) {
        KycResponse res = kycService.submit(userId, req);
        String msg = messageSource.getMessage("KYC_SUBMIT_SUCCESS", null, locale);
        return ResponseEntity.ok(ApiResponseUtil.success(res, "KYC_SUBMIT_SUCCESS", msg));
    }
}
