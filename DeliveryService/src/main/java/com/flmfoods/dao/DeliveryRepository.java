package com.flmfoods.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flmfoods.model.DeliveryPerson;

public interface DeliveryRepository extends JpaRepository<DeliveryPerson, Long>{

	
}
