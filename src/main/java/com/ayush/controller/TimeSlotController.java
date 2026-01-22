package com.ayush.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ayush.dto.TimeSlotRequestDTO;
import com.ayush.dto.TimeSlotResponseDTO;
import com.ayush.service.TimeSlotService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
@Tag(name = "Time Slots", description = "APIs for managing provider time slots")
@RestController
@RequestMapping("/api/providers")
@RequiredArgsConstructor
public class TimeSlotController {
	
private final TimeSlotService service;



@Operation(summary = "Create Time Slot for provider")
@PostMapping("/{providerId}/slots")
public ResponseEntity<TimeSlotResponseDTO> createdSlot(@PathVariable Long providerId,@Valid @RequestBody TimeSlotRequestDTO dto){
	
	TimeSlotResponseDTO dto2=service.createSlot(providerId, dto);
	
return new ResponseEntity<>(dto2,HttpStatus.CREATED);
	
}

@Operation(summary = "Get available slots for provider")
@GetMapping("/{poviderId}/slots/available")
public ResponseEntity<List<TimeSlotResponseDTO>> getAvailableSlotByProviderId(@PathVariable Long poviderId){
	List<TimeSlotResponseDTO> dtos=service.getAvailableSlotsByProvider(poviderId);
	return ResponseEntity.ok(dtos);
}
	
}
