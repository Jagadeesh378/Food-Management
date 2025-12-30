package com.flmfoods.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.flmfoods.orderResponseDto.OrderResponseDto;
import com.flmfoods.requestDto.OrderRequestDto;
import com.flmfoods.service.OrderService;
import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/orders")
@Transactional()
public class OrderController {
	
	
	private final OrderService orderService;
	
	public OrderController (OrderService orderService) {
		
		this.orderService=orderService;
	}
	
	@PostMapping("/placeOrder")
	public ResponseEntity<OrderResponseDto> placeOrder(@RequestBody OrderRequestDto orderRequestDto){
		
		 OrderResponseDto orderReponseFromOrder = orderService.placeOrder(orderRequestDto);
		
		 return ResponseEntity.status(HttpStatus.CREATED).body(orderReponseFromOrder);
	}
	
	@PutMapping("/updateorder/{orderId}/{status}")
	public ResponseEntity<OrderResponseDto> updateOrder(@PathVariable(name="orderId") long orderId, @PathVariable(name="status") String status){
		
		return orderService.updateOrder(orderId,status);
	}
	
	@GetMapping("getOrder/{orderId}")
	public ResponseEntity<OrderResponseDto> getOrder(@PathVariable(name="orderId") long orderId){
		
		return orderService.getOrder(orderId);
	}
	
	@DeleteMapping("/cancelOrder/{orderId}")
	public ResponseEntity<String> cancelOrder(@PathVariable(name ="orderId") long orderId){
		
		String cancelOrder = orderService.cancelOrder(orderId);
		
		return ResponseEntity.ok(cancelOrder);
		
	}
	
//	@PostMapping("provideRating/{orderId}")
//	public ResponseEntity<String> provideRating(@RequestParam(name="deliveryRating") String deliveryRating, @RequestParam(name="itemRating") String itemRating, @RequestParam(name="restaurantItemRating") String restaurantRating, @PathVariable(name="orderId") long orderId) {
//		
//		return orderService.provideRating(orderId, deliveryRating, itemRating, restaurantRating);
//	}
	
	@GetMapping("/userOrders/{userId}")
	public ResponseEntity<List<OrderResponseDto>> getAllOrders(@PathVariable(name="userId") long userId){
		
		 List<OrderResponseDto> allOrders = orderService.getAllUserOrders(userId);
		 
		 return ResponseEntity.ok(allOrders);
	
	}
	
	@DeleteMapping("/deleteOrders/{userId}")
	public String deleteOrder(@PathVariable(name="userId") long userId) {
		
		return orderService.deleteOrders(userId);
	}
	
}
