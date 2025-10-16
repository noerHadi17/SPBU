package com.wms.crp.exception;

import com.wms.crp.web.ApiResponseUtil;
import com.wms.crp.web.ResponseWrapper;
import jakarta.validation.ConstraintViolationException;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@ControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {
    private final MessageSource messageSource;

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseWrapper<Void>> handleValidation(MethodArgumentNotValidException ex, Locale locale) {
        List<String> messages = ex.getBindingResult().getAllErrors().stream()
                .map(err -> err.getDefaultMessage())
                .collect(Collectors.toList());
        return ResponseEntity.badRequest().body(ApiResponseUtil.validationErrors(messages));
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ResponseWrapper<Void>> handleConstraint(ConstraintViolationException ex, Locale locale) {
        List<String> messages = ex.getConstraintViolations().stream().map(v -> v.getMessage()).collect(Collectors.toList());
        return ResponseEntity.badRequest().body(ApiResponseUtil.validationErrors(messages));
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ResponseWrapper<Void>> handleBusiness(BusinessException ex, Locale locale) {
        String msg = messageSource.getMessage(ex.getMessage(), null, ex.getMessage(), locale);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponseUtil.error(ex.getMessage(), msg));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseWrapper<Void>> handleOther(Exception ex, Locale locale) {
        String msg = messageSource.getMessage("INTERNAL_ERROR", null, "Unexpected", locale);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ApiResponseUtil.error("INTERNAL_ERROR", msg));
    }
}

