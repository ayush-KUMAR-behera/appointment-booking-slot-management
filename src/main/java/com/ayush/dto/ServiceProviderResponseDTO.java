package com.ayush.dto;

import java.time.LocalDateTime;

import com.ayush.entity.enums.ProviderStatus;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ServiceProviderResponseDTO {

	private Long id;
	private String name;
	private String email;
	private String specialization;
	private ProviderStatus status;
	private LocalDateTime createdAt;
}
