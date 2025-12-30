package com.flmfoods.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.flmfoods.requestDto.OrderRequestDto;
import com.flmfoods.requestDto.UserRequestDto;
import com.flmfoods.responseDto.OrderResponseDto;
import com.flmfoods.responseDto.UserResponseDto;
import com.flmfoods.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
	
	public final UserService userService;
	
	public UserController(UserService userService) {
		this.userService = userService;
	}
	
	@PostMapping("/placeorder")
	public ResponseEntity<OrderResponseDto> placeOrder(@RequestBody OrderRequestDto orderRequestDto){
		
		ResponseEntity<OrderResponseDto> placedOrderfromUser = userService.placeOrderfromUser(orderRequestDto);
		
		return placedOrderfromUser;
	}
	
	@DeleteMapping("/cancelOrder/{orderId}")
	public ResponseEntity<String> cancelOrder(@PathVariable(name ="orderId") long orderId){
		
	return userService.cancelOrder(orderId);
	
	}
	
//	@PostMapping("provideRating/{orderId}")
//	public ResponseEntity<String> giveRating(@RequestParam(name="deliveryRating") String deliveryRating, @RequestParam(name="itemRating") String itemRating, @RequestParam(name="restaurantItemRating") String restaurantRating, @PathVariable(name="orderId") long orderId) {
//		
//		return userService.provideRating(orderId, deliveryRating,itemRating,restaurantRating);
//	}
	
	@GetMapping("/{orderId}")
	public ResponseEntity<OrderResponseDto> getOrder(@PathVariable(name = "orderId")long orderId){
		
		ResponseEntity<OrderResponseDto> orderResponse = userService.getOrder(orderId);
		
		return orderResponse;
	}
	
	@GetMapping("/orders/{userId}")
	public ResponseEntity<List<OrderResponseDto>> getAllOrders(@PathVariable(name ="userId") long userId){
		
		return userService.getAllOrders(userId);
	}
	
	@PostMapping("/register")
	public ResponseEntity<UserResponseDto> registerUser(@RequestBody UserRequestDto userRequestDto){
		
		UserResponseDto userResponseDto = userService.registerUser(userRequestDto);
		
		return ResponseEntity.ok(userResponseDto);
	}
	 
	@GetMapping()
	public ResponseEntity<List<UserResponseDto>> getUsers(){
		
		List<UserResponseDto> userResponseDto = userService.getAllUsers();
		
		return ResponseEntity.ok(userResponseDto);
	}
	
	@DeleteMapping("/deleteOrders/{userId}")
	public ResponseEntity<String> deleteOrders(@PathVariable(name="userId") long userId){
		
		String deleteOrders = userService.deleteOrders(userId);
		
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(deleteOrders);
	}
}
