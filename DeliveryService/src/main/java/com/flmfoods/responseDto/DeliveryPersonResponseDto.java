package com.flmfoods.responseDto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryPersonResponseDto {

	private long deliveryPersonId;

	private String deliveryPersonName;

	private String phoneNumber;

	private String deliveryPersonEmail;

	private boolean isDeliveryPersonAvailable;

	private String rating;
	
	 private List<DeliveryAssignmentResponseDto> deliveryAssignments;
}
