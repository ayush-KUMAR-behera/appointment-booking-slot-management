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

import com.ayush.dto.ServiceProviderRequestDTO;
import com.ayush.dto.ServiceProviderResponseDTO;
import com.ayush.service.ServiceProviderService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/providers")
@RequiredArgsConstructor
@Tag(name = "Service_Provider_Controller",description = "APIs for managing service providers")
public class ServiceProviderController {
	
	private final ServiceProviderService providerService;
	
	@Operation(summary = "Create service provider",description = "here create deatils about service provider")
	@PostMapping
	public ResponseEntity<ServiceProviderResponseDTO> createProvider(@Valid @RequestBody ServiceProviderRequestDTO dto){
		
		ServiceProviderResponseDTO dto2=providerService.createProvider(dto);
		return new ResponseEntity<>(dto2,HttpStatus.CREATED);
	}
	
	@Operation(summary = "Get provoider Detail's by provide id")
	@GetMapping("/{id}")
	public ResponseEntity<ServiceProviderResponseDTO> getProviderById(@PathVariable Long id){
		ServiceProviderResponseDTO dto=providerService.getProviderById(id);
		return  ResponseEntity.ok(dto);
	}
	
	@Operation(summary = "Get all Providers")
	@GetMapping
	public ResponseEntity<List<ServiceProviderResponseDTO>> getAllProviders(){
		List<ServiceProviderResponseDTO> dtos=providerService.getAllProviders();
		return ResponseEntity.ok(dtos);
	}
	

}
