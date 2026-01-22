package com.ayush.entity;

import java.time.LocalDateTime;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import  com.ayush.entity.enums.AppointmentStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name="appointment")
public class Appointment {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private String username;
	@Column(nullable = false,unique = true)
	private String userEmail;
	
	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private AppointmentStatus status;
	
	@OneToOne
	@JoinColumn(name = "slot_id")
	@JsonIgnore
	private TimeSlot slot;
	
	private LocalDateTime createdAt;
	
	@PrePersist
	public void onCreate() {
		this.createdAt=LocalDateTime.now();
	}
	
}
