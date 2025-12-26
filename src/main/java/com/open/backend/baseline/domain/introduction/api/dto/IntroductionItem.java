package com.open.backend.baseline.domain.introduction.api.dto;

public record IntroductionItem(
        String itemId,
        String title,
        Object content,
        Integer order
) {}
