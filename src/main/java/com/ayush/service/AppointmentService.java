package com.ayush.service;

import com.ayush.dto.AppointmentRequestDTO;
import com.ayush.dto.AppointmentResponseDTO;

public interface AppointmentService {

	AppointmentResponseDTO bookAppointment(Long slotId,AppointmentRequestDTO dto);
	AppointmentResponseDTO cancelAppointment(Long appointmentId);
}
