package com.ayush.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.ayush.dto.ServiceProviderRequestDTO;
import com.ayush.dto.ServiceProviderResponseDTO;
import com.ayush.entity.ServiceProvider;
import com.ayush.entity.enums.ProviderStatus;
import com.ayush.exception.ResourceNotFoundException;
import com.ayush.repository.ServiceProviderRepository;
import com.ayush.service.ServiceProviderService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ServiceProviderImpl implements ServiceProviderService{
	
	private final ModelMapper mapper;
	private final ServiceProviderRepository repo;
	
	private ServiceProvider mapToEntity(ServiceProviderRequestDTO dto) {
		return mapper.map(dto,ServiceProvider.class);
	}

	private ServiceProviderResponseDTO mapToDto(ServiceProvider provider) {
		return mapper.map(provider,ServiceProviderResponseDTO.class);
	}
	
	@Override
	public ServiceProviderResponseDTO createProvider(ServiceProviderRequestDTO dto) {
		ServiceProvider provider=mapToEntity(dto);
		provider.setStatus(ProviderStatus.ACTIVE);
		ServiceProvider saveProvider= repo.save(provider);
		return mapToDto(saveProvider);
	}

	@Override
	public ServiceProviderResponseDTO getProviderById(Long providerId) {

		ServiceProvider provider=repo.findById(providerId).orElseThrow(()->
			new ResourceNotFoundException("Provider not find with id:"+providerId)
		);
		return mapToDto(provider);
	}

	@Override
	public List<ServiceProviderResponseDTO> getAllProviders() {
		List<ServiceProvider> listProvider=repo.findAll();
		List<ServiceProviderResponseDTO> listResponse=new ArrayList<ServiceProviderResponseDTO>();
		for(ServiceProvider sp:listProvider) {
			listResponse.add(mapToDto(sp));
		}
		return listResponse;
	}



}
