package com.flmfoods.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="delivery_persons")
public class DeliveryPerson {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long deliveryPersonId;
	
	private String deliveryPersonName;
	
	private String aadharNumber;
	
	private String phoneNumber;
	
	private String deliveryPersonEmail;
	
	private boolean isDeliveryPersonAvailable;
	
	private String rating;
	
	@OneToMany(cascade = CascadeType.ALL, mappedBy = "deliveryPerson")
	private List<DeliveryAssignment> deliveryAssignments;

	public DeliveryPerson(String deliveryPersonName, String aadharNumber, String phoneNumber,
			String deliveryPersonEmail, boolean isDeliveryPersonAvailable, String rating,
			List<DeliveryAssignment> deliveryAssignments) {
		
		this.deliveryPersonName = deliveryPersonName;
		this.aadharNumber = aadharNumber;
		this.phoneNumber = phoneNumber;
		this.deliveryPersonEmail = deliveryPersonEmail;
		this.isDeliveryPersonAvailable = isDeliveryPersonAvailable;
		this.rating = rating;
		this.deliveryAssignments = deliveryAssignments;
	}
	
	
	
}
