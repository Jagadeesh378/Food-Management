package com.flmfoods.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="delivery_assigments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryAssignment {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long deliveryAssignmentId;
	
	private String status;
	
	private String deliveryAssignedTime;
	
	private long orderId;
	
	@ManyToOne
	@JoinColumn(name="deliveryPersonId", nullable = false)
	private DeliveryPerson deliveryPerson;

	public DeliveryAssignment(String status, String deliveryAssignedTime, long orderId, DeliveryPerson deliveryPerson) {
	
		this.status = status;
		this.deliveryAssignedTime = deliveryAssignedTime;
		this.orderId = orderId;
		this.deliveryPerson = deliveryPerson;
	}
	
}
