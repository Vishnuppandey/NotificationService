package com.notification.controller;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.notification.common.ApiResponse;
import com.notification.dto.NotificationRequestDto;
import com.notification.dto.NotificationResponseDto;
import com.notification.service.NotificationService;

@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(
            NotificationService service) {
        this.service = service;
    }

    @PostMapping
    public ApiResponse<NotificationResponseDto> create(
            @Validated
            @RequestBody
            NotificationRequestDto dto) {

        return new ApiResponse<>(
                true,
                "Notification accepted",
                service.create(dto)
        );
    }
}