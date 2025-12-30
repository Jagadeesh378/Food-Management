package com.flmfoods.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flmfoods.model.DeliveryAssignment;

public interface DeliveryAssignmentRepository extends JpaRepository<DeliveryAssignment, Long>{

	Optional<DeliveryAssignment> findByOrderId(long orderId);
}
