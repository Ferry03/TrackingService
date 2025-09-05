package com.example.TrackingService.controller;


import com.example.TrackingService.dto.TrackingRecordRequestDTO;
import com.example.TrackingService.dto.TrackingRecordResponseDTO;
import com.example.TrackingService.service.TrackingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tracking")
@RequiredArgsConstructor
public class TrackingController {
    private final TrackingService service;

    @PostMapping
    @Operation(summary = "Créer un enregistrement de suivi")
    @ApiResponse(responseCode = "200", description = "Enregistrement créé")
    public ResponseEntity<TrackingRecordResponseDTO> createTrackingRecord(@RequestBody @Valid TrackingRecordRequestDTO request) {
        return ResponseEntity.ok(service.createTrackingRecord(request));
    }
}
