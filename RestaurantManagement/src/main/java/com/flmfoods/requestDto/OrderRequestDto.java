package com.flmfoods.requestDto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequestDto {

	private String price;

	private long restaurantId;

	private long userId;

	private List<OrderItemRequestDto> orderItemsRequestDto;
}
