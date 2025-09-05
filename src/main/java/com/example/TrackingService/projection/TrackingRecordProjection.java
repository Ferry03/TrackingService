package com.example.TrackingService.projection;



import com.example.TrackingService.model.TrackingRecordCreatedEvent;
import com.example.TrackingService.model.TrackingRecordView;
import com.example.TrackingService.repository.TrackingRecordViewRepository;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class TrackingRecordProjection {
    private final TrackingRecordViewRepository repository;

    @EventHandler
    public void on(TrackingRecordCreatedEvent event) {
        TrackingRecordView view = new TrackingRecordView();
        view.setPackageId(event.getPackageId());
        view.setStatus(event.getStatus());
        view.setLastUpdated(LocalDateTime.now());
        repository.save(view);
    }
}