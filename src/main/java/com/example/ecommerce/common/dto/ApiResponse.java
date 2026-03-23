package com.example.ecommerce.common.dto;


import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.data.domain.Page;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(
        T data,
        String message,
        Object error,
        PageMeta meta
) {

    public static <T> ApiResponse<T> success(T data, String message) {
        return new ApiResponse<>(data, message, null, null);
    }

    public static <T> ApiResponse<T> error(String message, Object errorDetails) {
        return new ApiResponse<>(null, message, errorDetails, null);
    }

    public static <T> ApiResponse<List<T>> paged(Page<T> page, String message) {
        PageMeta meta = new PageMeta(
                page.getTotalElements(),
                page.getNumber(),
                page.getSize(),
                page.getTotalPages()
        );
        return new ApiResponse<>(page.getContent(), message, null, meta);
    }

    public record PageMeta(
            long total,
            int page,
            int limit,
            int totalPages
    ) {
    }
}
