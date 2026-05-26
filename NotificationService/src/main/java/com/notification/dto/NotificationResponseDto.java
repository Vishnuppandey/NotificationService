package com.notification.dto;

import java.util.UUID;

public record NotificationResponseDto(
        UUID requestId,
        String status
) {
}