package com.ayush.dto;

import java.time.LocalDateTime;
import com.ayush.entity.enums.AppointmentStatus;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AppointmentResponseDTO {

	private Long id;
	private String userName;
	private String userEmail;
	private AppointmentStatus status;
	private Long slotId;
	private LocalDateTime createdAt;
}
