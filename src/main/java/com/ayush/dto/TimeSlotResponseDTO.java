package com.ayush.dto;

import java.time.LocalTime;

import com.ayush.entity.enums.SlotStatus;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class TimeSlotResponseDTO {
	private Long id;
	@Schema(example = "10:00")
	private LocalTime startTime;
	@Schema(example = "11:00")
	private LocalTime endTime;
	private SlotStatus status;
}
