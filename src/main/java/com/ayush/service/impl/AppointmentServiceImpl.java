package com.ayush.service.impl;

import org.modelmapper.ModelMapper;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ayush.dto.AppointmentRequestDTO;
import com.ayush.dto.AppointmentResponseDTO;
import com.ayush.entity.Appointment;
import com.ayush.entity.TimeSlot;
import com.ayush.entity.enums.AppointmentStatus;
import com.ayush.entity.enums.SlotStatus;
import com.ayush.exception.ResourceNotFoundException;
import com.ayush.exception.SlotAlreadyBookedException;
import com.ayush.repository.AppointmentRepository;
import com.ayush.repository.TimeSlotRepository;
import com.ayush.service.AppointmentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AppointmentServiceImpl  implements AppointmentService{

	private final ModelMapper mapper;
	private final AppointmentRepository appointmentRepo;
	private final TimeSlotRepository slotRepo;
	
	public Appointment mapToEntity(AppointmentRequestDTO dto) {
		return mapper.map(dto,Appointment.class);
	}
	
	public AppointmentResponseDTO mapToDto(Appointment appointment) {
		return mapper.map(appointment,AppointmentResponseDTO.class);
	}
	
	@Override
	public AppointmentResponseDTO bookAppointment(Long slotId, AppointmentRequestDTO dto) {
		
		TimeSlot slot=slotRepo.findById(slotId).orElseThrow(()->new ResourceNotFoundException("No slot available in this id:"+slotId));
		if(slot.getStatus()==SlotStatus.AVAILABLE) {
			Appointment appointment=mapToEntity(dto);
			appointment.setStatus(AppointmentStatus.BOOKED);
			appointment.setSlot(slot);
			slot.setStatus(SlotStatus.BOOKED);
			slotRepo.save(slot);
			Appointment saved=appointmentRepo.save(appointment);
			AppointmentResponseDTO response=mapToDto(saved);
			response.setSlotId(saved.getSlot().getId());
			return response;
		}else {
			throw new SlotAlreadyBookedException("Slot Already Book with this id:"+slotId);
		}
	
	}

	@Override
	public AppointmentResponseDTO cancelAppointment(Long appointmentId) {
		
		Appointment appointment=appointmentRepo.findById(appointmentId).orElseThrow(()->
		new ResourceNotFoundException("Appointment details not founfd with this id:"+appointmentId));
		
		appointment.setStatus(AppointmentStatus.CANCELLED);
		TimeSlot slot=appointment.getSlot();
		slot.setStatus(SlotStatus.AVAILABLE);
		Appointment saved=appointmentRepo.save(appointment);
		AppointmentResponseDTO response=mapToDto(saved);
		response.setSlotId(saved.getSlot().getId());
		return response;
	}


}
