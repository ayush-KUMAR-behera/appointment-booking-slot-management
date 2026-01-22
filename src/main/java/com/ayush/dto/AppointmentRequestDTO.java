package com.ayush.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AppointmentRequestDTO {

	@NotBlank(message = "enter you name")
	private String userName;
	@Email(message = "enter your email")
	private String userEmail;
}
