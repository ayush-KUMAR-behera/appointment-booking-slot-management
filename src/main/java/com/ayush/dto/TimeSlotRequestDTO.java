package com.ayush.dto;

import java.time.LocalTime;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class TimeSlotRequestDTO {
	@Schema(example = "10:00")
	private LocalTime  startTime;
	@Schema(example = "10:00")
	private LocalTime endTime;

	
}
