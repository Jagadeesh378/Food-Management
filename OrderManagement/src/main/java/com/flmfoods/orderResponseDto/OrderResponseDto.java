package com.flmfoods.orderResponseDto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@AllArgsConstructor
@Builder
public class OrderResponseDto {

private long orderId;
	
	private String status;
	
	private String price;
	
	private String restaurantName;
	
	private List<OrderItemResponseDto> orderItemsResponseDto;
	
}
