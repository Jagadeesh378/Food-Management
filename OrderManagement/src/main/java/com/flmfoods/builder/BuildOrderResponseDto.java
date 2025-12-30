package com.flmfoods.builder;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.client.RestTemplate;

import com.flmfoods.model.Order;
import com.flmfoods.model.OrderItem;
import com.flmfoods.orderResponseDto.OrderItemResponseDto;
import com.flmfoods.orderResponseDto.OrderResponseDto;


public class BuildOrderResponseDto {
	
//	public final RestTemplate restTemplate;
//	
//	public BuildOrderResponseDto(RestTemplate restTemplate) {
//	
//		this.restTemplate = restTemplate;
//	}
//
//
//	public BuildOrderResponseDto() {
//		this.restTemplate = new RestTemplate();
//	}
//

	public static OrderResponseDto buildOrderReposeFromOrder(Order order) {
		
	   return OrderResponseDto.builder()
		.orderId(order.getOrderId())
		.status(order.getStatus())
		.price(order.getOrderPrice())
		.orderItemsResponseDto(buildOrderItemResponseDtoFromOrderItem(order.getOrderItems()))
		.build();
		
	}
	
	public static List<OrderItemResponseDto> buildOrderItemResponseDtoFromOrderItem(List<OrderItem> orderItems){
		
		List<OrderItemResponseDto> orderItemResponseDtosList = new ArrayList<>();
		
		for(OrderItem orderItem : orderItems) {
			
			OrderItemResponseDto orderItemResponseDto = OrderItemResponseDto.builder()
			.orderItemId(orderItem.getOrderItemId())
			.itemId(orderItem.getItemId())
			.quantity(orderItem.getQuantity())
			.build();	
		//	orderItemResponseDto.setItemName(buildOrderResponseDto.getItemNamewith(orderItem.getItemId()));
			orderItemResponseDtosList.add(orderItemResponseDto);	
		}
		
		return orderItemResponseDtosList;
	}

//	public String getItemNamewith(long itemId) {
//		String name = restTemplate.getForObject("http://localhost:8002/restaurants/itemName/" + itemId, String.class);
//		System.out.println(name);
//		return name;
	}
