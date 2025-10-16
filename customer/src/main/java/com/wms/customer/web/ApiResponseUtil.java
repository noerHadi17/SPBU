package com.wms.customer.web;

import java.util.Collections;
import java.util.List;

public final class ApiResponseUtil {
    private ApiResponseUtil() {}

    public static <T> ResponseWrapper<T> success(T data, String messageCode, String message) {
        return ResponseWrapper.<T>builder()
                .success(true)
                .data(data)
                .messages(message != null ? List.of(message) : null)
                .messageCodes(messageCode != null ? List.of(messageCode) : null)
                .build();
    }

    public static ResponseWrapper<Void> error(String code, String message) {
        return ResponseWrapper.<Void>builder()
                .success(false)
                .errors(message != null ? List.of(message) : null)
                .errorCodes(code != null ? List.of(code) : null)
                .data(null)
                .build();
    }

    public static ResponseWrapper<Void> validationErrors(List<String> messages) {
        return ResponseWrapper.<Void>builder()
                .success(false)
                .errors(messages)
                .errorCodes(Collections.emptyList())
                .data(null)
                .build();
    }
}

