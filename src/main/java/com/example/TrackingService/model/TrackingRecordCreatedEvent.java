package com.example.TrackingService.model;

import lombok.Data;

@Data
public class TrackingRecordCreatedEvent {
    private String packageId;
    private String status;
}