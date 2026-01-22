package com.ayush.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ServiceProviderRequestDTO {
	
	@NotBlank(message = "enter a valid name")
	private String name;
	@Email(message = "enter a valid email(abc@gmail.com)")
	private String email;
	@NotBlank(message = "enter your specialization")
	private String specialization;
}
