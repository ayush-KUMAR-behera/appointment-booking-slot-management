package com.ayush.entity;

import java.time.LocalDateTime;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import com.ayush.entity.enums.SlotStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "time_slot")
public class TimeSlot {


		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Long id;
		
		
		@Column(nullable = false)
		private LocalTime startTime;
		@Column(nullable = false)
		private LocalTime endTime;
		@Enumerated(EnumType.STRING)
		private SlotStatus status;
		
		
		
		@ManyToOne(fetch = FetchType.LAZY)
		@JoinColumn(name = "provider_Id")
		@JsonIgnore
		private ServiceProvider provider;
		
		@OneToOne(mappedBy = "slot")
		@JsonIgnore
		private Appointment appointment;
		
		@Column(updatable = false)
		private LocalDateTime createdAt;
		
		@PrePersist
		public void onCreate() {
			this.createdAt=LocalDateTime.now();
		}	


	}

	
