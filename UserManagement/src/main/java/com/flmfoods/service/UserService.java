package com.flmfoods.service;

import java.util.List;
import org.springframework.http.ResponseEntity;
import com.flmfoods.requestDto.OrderRequestDto;
import com.flmfoods.requestDto.UserRequestDto;
import com.flmfoods.responseDto.OrderResponseDto;
import com.flmfoods.responseDto.UserResponseDto;

public interface UserService {

	ResponseEntity<OrderResponseDto> placeOrderfromUser(OrderRequestDto orderRequestDto);

	ResponseEntity<String> cancelOrder(long orderId);

//	ResponseEntity<String> provideRating(long orderId, String deliveryRating, String itemRating, String restaurantRating);

	ResponseEntity<OrderResponseDto> getOrder(long orderId);

	ResponseEntity<List<OrderResponseDto>> getAllOrders(long userId);

	List<UserResponseDto> getAllUsers();

	UserResponseDto registerUser(UserRequestDto userRequestDto);

	String deleteOrders(long userId);
}
