package com.example.TrackingService.controller;


import com.example.TrackingService.dto.TrackingRecordRequestDTO;
import com.example.TrackingService.dto.TrackingRecordResponseDTO;
import com.example.TrackingService.service.TrackingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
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
    public ResponseEntity<TrackingRecordResponseDTO> createTrackingRecord(@RequestBody TrackingRecordRequestDTO request) {
        return ResponseEntity.ok(service.createTrackingRecord(request));
    }

    @GetMapping("/{packageId}")
    @Operation(summary = "Récupérer un enregistrement de suivi")
    @ApiResponse(responseCode = "200", description = "Enregistrement récupéré")
    @ApiResponse(responseCode = "404", description = "Enregistrement non trouvé")
    public ResponseEntity<TrackingRecordResponseDTO> getTrackingRecord(@PathVariable String packageId) {
        return ResponseEntity.ok(service.getTrackingRecord(packageId));
    }
}
