package com.notification.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.notification.common.ApiResponse;

@RestController
public class HealthController {

    @GetMapping("/api/v1/health")
    public ApiResponse<String> health() {

        return new ApiResponse<>(
                true,
                "Application Running",
                "OK"
        );
    }

}
