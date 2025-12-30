package com.flmfoods.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.flmfoods.requestDto.RestaurantRequestDto;
import com.flmfoods.responseDto.OrderResponseDto;
import com.flmfoods.responseDto.RestaurantCreateResponseDto;

public interface Deliveryservices {

	ResponseEntity<OrderResponseDto> updateOrder(long orderId, String status);

	ResponseEntity<RestaurantCreateResponseDto> addRestaurant(RestaurantRequestDto restaurantRequestDto);

	ResponseEntity<OrderResponseDto> getOrder(long orderId);

	String provideRating(long orderId, String rating);

	
}
