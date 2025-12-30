package com.flmfoods.requestDto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryAssignmentRequestDto {

	private String status;

	private String deliveryAssignedTime;

	private long orderId;

	private long deliveryPersonId;
}
