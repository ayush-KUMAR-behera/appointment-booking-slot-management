package com.ayush.service;

import java.util.List;

import com.ayush.dto.TimeSlotRequestDTO;
import com.ayush.dto.TimeSlotResponseDTO;


public interface TimeSlotService {
	
	TimeSlotResponseDTO createSlot(Long providerId,TimeSlotRequestDTO dto);
	List<TimeSlotResponseDTO> getAvailableSlotsByProvider(Long providerId);
}
