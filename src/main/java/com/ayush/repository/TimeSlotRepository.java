package com.ayush.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ayush.entity.ServiceProvider;
import com.ayush.entity.TimeSlot;

public interface TimeSlotRepository extends JpaRepository<TimeSlot,Long> {

	List<TimeSlot> findByProvider(ServiceProvider provider);
}
