package com.neel.opl.donor_service.proxy;

import org.springframework.data.domain.Page;

import java.util.List;

/**
 * Wraps Spring's Page into a clean response shape the frontend expects:
 * { content, totalPages, totalElements, size, number }
 */
public record PageResponse<T>(
        List<T> content,
        int totalPages,
        long totalElements,
        int size,
        int number
) {
    public static <T> PageResponse<T> from(Page<T> page) {
        return new PageResponse<>(
                page.getContent(),
                page.getTotalPages(),
                page.getTotalElements(),
                page.getSize(),
                page.getNumber()
        );
    }
}
