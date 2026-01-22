package com.ayush.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ayush.dto.AppointmentRequestDTO;
import com.ayush.dto.AppointmentResponseDTO;
import com.ayush.service.AppointmentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
@Tag(description = "Just Take a Action and GetYour Appointment", name = "Appointment Controller")
public class AppointmentController {
	
	private final AppointmentService service;
	
	@Operation(summary = "Book your Appintment here",description = "book appointment w.r.t to slotTime")
	@PostMapping("/slots/{slotId}/book")
	public ResponseEntity<AppointmentResponseDTO> bookAppointment(@PathVariable Long slotId,@Valid @RequestBody AppointmentRequestDTO dto){
		AppointmentResponseDTO dto2=service.bookAppointment(slotId, dto);
		return new ResponseEntity<>(dto2,HttpStatus.CREATED);
	}
	
	@Operation(summary = "Cancel your appointment",description = "Cancel your appointment here")
	@PutMapping("/{appointmentId}/cancel")
	public ResponseEntity<AppointmentResponseDTO> cancelAppointment(@PathVariable Long appointmentId){
			AppointmentResponseDTO dto=service.cancelAppointment(appointmentId);
			return ResponseEntity.ok(dto);
	}

}
