package com.example.TrackingService.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class TrackingRecordView {
    @Id
    private String packageId;
    private String status;
    private LocalDateTime lastUpdated;
}