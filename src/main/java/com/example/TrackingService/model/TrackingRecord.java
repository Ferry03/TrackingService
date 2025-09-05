package com.example.TrackingService.model;


import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
@NoArgsConstructor
public class TrackingRecord {
    @AggregateIdentifier
    private String packageId;

    @CommandHandler
    public TrackingRecord(CreateTrackingRecordCommand command) {
        apply(new TrackingRecordCreatedEvent(command.getPackageId(), command.getStatus()));
    }

    @EventSourcingHandler
    public void on(TrackingRecordCreatedEvent event) {
        this.packageId = event.getPackageId();
    }
}