package com.flmfoods.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.flmfoods.orderResponseDto.OrderResponseDto;
import com.flmfoods.requestDto.OrderRequestDto;

public interface OrderService {

	OrderResponseDto placeOrder(OrderRequestDto orderRequestDto);

	ResponseEntity<OrderResponseDto> updateOrder(long orderId,String status);

	ResponseEntity<OrderResponseDto> getOrder(long orderId);

	String cancelOrder(long orderId);

//	ResponseEntity<String> provideRating(long orderId, String deliveryRating, String itemRating,
//			String restaurantRating);

	List<OrderResponseDto> getAllUserOrders(long userId);

	String deleteOrders(long userId);
}
