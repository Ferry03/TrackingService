package com.example.TrackingService.mapper;


import com.example.TrackingService.dto.TrackingRecordRequestDTO;
import com.example.TrackingService.dto.TrackingRecordResponseDTO;
import com.example.TrackingService.model.CreateTrackingRecordCommand;
import com.example.TrackingService.model.TrackingRecordView;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TrackingMapper {
    CreateTrackingRecordCommand toCommand(TrackingRecordRequestDTO dto);
    TrackingRecordResponseDTO toDto(TrackingRecordView view);
}