package com.open.backend.baseline.domain.introduction.api.dto;

public record PaginationInfo(
        Integer currentPage,
        Integer totalPages,
        Integer totalItems,
        Integer pageSize
) {}
