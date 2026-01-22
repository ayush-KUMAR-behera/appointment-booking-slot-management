package com.ayush.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import com.ayush.dto.TimeSlotRequestDTO;
import com.ayush.dto.TimeSlotResponseDTO;
import com.ayush.entity.ServiceProvider;
import com.ayush.entity.TimeSlot;
import com.ayush.entity.enums.SlotStatus;
import com.ayush.exception.InvalidTimeSlotException;
import com.ayush.exception.ResourceNotFoundException;
import com.ayush.repository.ServiceProviderRepository;
import com.ayush.repository.TimeSlotRepository;
import com.ayush.service.TimeSlotService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TimeSlotImpl implements TimeSlotService {

	private final TimeSlotRepository slotRepo;
	private final ServiceProviderRepository providerRepo ;
	private final ModelMapper mapper;
	
	public TimeSlot mapToEntity(TimeSlotRequestDTO dto) {
		return mapper.map(dto,TimeSlot.class);
	}
	
	public TimeSlotResponseDTO mapToDto(TimeSlot slot) {
		return mapper.map(slot,TimeSlotResponseDTO.class);
	}
	
	
	@Override
	public TimeSlotResponseDTO createSlot(Long providerId, TimeSlotRequestDTO dto) {
		
		ServiceProvider provider=providerRepo.findById(providerId).
				orElseThrow(()->new ResourceNotFoundException("Provider not exixt with id:"+providerId));
		if (!dto.getStartTime().isBefore(dto.getEndTime())) {
		    throw new InvalidTimeSlotException("Start time must be before end time");
		}

		
		TimeSlot slot=mapToEntity(dto);
		slot.setProvider(provider);
		slot.setStatus(SlotStatus.AVAILABLE);
		TimeSlot saveSlot=slotRepo.save(slot);
		return mapToDto(saveSlot);
	}

	@Override
	public List<TimeSlotResponseDTO> getAvailableSlotsByProvider(Long providerId) {
		
		ServiceProvider provider=providerRepo.findById(providerId).
				orElseThrow(()->new ResourceNotFoundException("Provider not exixt with id:"+providerId));
		List<TimeSlot> slots=slotRepo.findByProvider(provider);
		
		List<TimeSlotResponseDTO> dtos=new ArrayList<TimeSlotResponseDTO>();
		for(TimeSlot slot:slots) {
			if(slot.getStatus()==SlotStatus.AVAILABLE) {
				dtos.add(mapToDto(slot));
			}
		}
		
		return dtos;
	}

	

}
