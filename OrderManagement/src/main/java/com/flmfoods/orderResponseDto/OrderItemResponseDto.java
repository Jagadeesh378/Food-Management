package com.flmfoods.orderResponseDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderItemResponseDto {

	private long orderItemId;
	
	private long itemId;
	
	private String itemName;
	
	private String quantity;
}
