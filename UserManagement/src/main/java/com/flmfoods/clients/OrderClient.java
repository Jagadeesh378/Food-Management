package com.flmfoods.clients;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.flmfoods.requestDto.OrderRequestDto;
import com.flmfoods.responseDto.OrderResponseDto;

@FeignClient(name ="OrderManagement")
public interface OrderClient {

	@PostMapping("/orders/placeOrder")
	public ResponseEntity<OrderResponseDto> placeOrder(@RequestBody OrderRequestDto orderRequestDto);
	
	@DeleteMapping("/orders/cancelOrder/{orderId}")
	public ResponseEntity<String> cancelOrder(@PathVariable(name ="orderId") long orderId);
	
//	@PostMapping("provideRating/{orderId}")
//	public ResponseEntity<String> provideRating(@RequestParam(name="deliveryRating") String deliveryRating, @RequestParam(name="itemRating") String itemRating, @RequestParam(name="restaurantItemRating") String restaurantRating, @PathVariable(name="orderId") long orderId) ;

	@GetMapping("/orders/getOrder/orderId")
	public ResponseEntity<OrderResponseDto> getOrder(long orderId);

	@GetMapping("/orders/userOrders/{userId}")
	public ResponseEntity<List<OrderResponseDto>> getAllOrders(@PathVariable(name="userId") long userId);

	@DeleteMapping("/orders/deleteOrders/{userId}")
	public String deleteOrders(@PathVariable(name="userId") long userId);
}
