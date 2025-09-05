package com.example.TrackingService.model;


import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
public class CreateTrackingRecordCommand {
    @TargetAggregateIdentifier
    private String packageId;
    private String status;
}