package com.example.TrackingService.repository;


import com.example.TrackingService.model.TrackingRecordView;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrackingRecordViewRepository extends JpaRepository<TrackingRecordView, String> {
}
