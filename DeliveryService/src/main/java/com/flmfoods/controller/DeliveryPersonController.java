package com.flmfoods.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flmfoods.requestDto.RestaurantRequestDto;
import com.flmfoods.responseDto.OrderResponseDto;
import com.flmfoods.responseDto.RestaurantCreateResponseDto;
import com.flmfoods.service.Deliveryservices;

@RestController
@RequestMapping("/delivery")
public class DeliveryPersonController {
	
	public final Deliveryservices deliveryserivce;
	
	public DeliveryPersonController(Deliveryservices deliveryserivce) {
		this.deliveryserivce = deliveryserivce;
	}

	@PutMapping("/updatestatus/{orderId}/{status}")
	public ResponseEntity<OrderResponseDto> updateOrderStatus(@PathVariable(name="orderId") long orderId, @PathVariable(name="status") String status) {
	
	return deliveryserivce.updateOrder(orderId,status);
		
	}
	
	@PostMapping("/add-restaurant")
	public ResponseEntity<RestaurantCreateResponseDto> addRestarurant(@RequestBody RestaurantRequestDto restaurantRequestDto){
		
		return deliveryserivce.addRestaurant(restaurantRequestDto);
	}
	
	@GetMapping("/get-order/{orderId}")
	public ResponseEntity<OrderResponseDto> getOrder(@PathVariable(name="orderId") long orderId){
		
		return deliveryserivce.getOrder(orderId);
	}
	
	@PostMapping("/provideRating/{orderId)")
	public ResponseEntity<String> provideDeliveryRating(long orderId, String rating){
		
		String message = deliveryserivce.provideRating(orderId, rating);
		
		return ResponseEntity.ok(null);
	}
}
