package com.example.TrackingService.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TrackingRecordResponseDTO {
    private String packageId;
    private String status;
    private LocalDateTime lastUpdated;
}
