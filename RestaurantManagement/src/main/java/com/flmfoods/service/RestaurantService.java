package com.flmfoods.service;

import com.flmfoods.requestDto.RestaurantRequestDto;
import com.flmfoods.responseDto.RestaurantCreateResponseDto;
import com.flmfoods.responseDto.RestaurantResponseDto;

public interface RestaurantService {

	public RestaurantCreateResponseDto addRestarurant(RestaurantRequestDto restaurantRequestDto);

	public RestaurantResponseDto getRestaurant(long restaurantId);

	public String getRestaurantName(long restaurantId);

//	public ResponseEntity<OrderResponseDto> placeOrder(OrderRequestDto orderRequestDto);
	
	public String getItemName(long itemId, long restaurantId);

	public String provideRating(long restaurantId, String restaurantRating);

	public String deleteRestaurant(long restaurantId);
	
}
