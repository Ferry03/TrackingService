package com.example.TrackingService.service;

import com.example.TrackingService.dto.TrackingRecordRequestDTO;
import com.example.TrackingService.dto.TrackingRecordResponseDTO;
import com.example.TrackingService.mapper.TrackingMapper;
import com.example.TrackingService.model.CreateTrackingRecordCommand;
import com.example.TrackingService.repository.TrackingRecordViewRepository;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TrackingService {
    private final CommandGateway commandGateway;
    private final TrackingRecordViewRepository repository;
    private final TrackingMapper mapper;

    public TrackingRecordResponseDTO createTrackingRecord(TrackingRecordRequestDTO request) {
        CreateTrackingRecordCommand command = mapper.toCommand(request);
        commandGateway.sendAndWait(command);
        return repository.findById(command.getPackageId())
                .map(mapper::toDto)
                .orElseThrow(() -> new RuntimeException("Tracking record not found"));
    }

    public TrackingRecordResponseDTO getTrackingRecord(String packageId) {
        return repository.findById(packageId)
                .map(mapper::toDto)
                .orElseThrow(() -> new RuntimeException("Tracking record not found"));
    }
}
