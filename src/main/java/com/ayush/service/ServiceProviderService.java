package com.ayush.service;

import java.util.List;

import com.ayush.dto.ServiceProviderRequestDTO;
import com.ayush.dto.ServiceProviderResponseDTO;

public interface ServiceProviderService {
	ServiceProviderResponseDTO  createProvider(ServiceProviderRequestDTO dto);
	ServiceProviderResponseDTO  getProviderById(Long providerId);
	List<ServiceProviderResponseDTO> getAllProviders();
	
}
