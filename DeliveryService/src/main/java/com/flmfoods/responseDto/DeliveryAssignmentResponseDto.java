package com.flmfoods.responseDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryAssignmentResponseDto {

	private long deliveryAssignmentId;

	private String status;

	private String deliveryAssignedTime;

	private long orderId;

	private long deliveryPersonId;

	private String deliveryPersonName;

}
