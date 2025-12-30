package com.flmfoods.service.impl;

import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.flmfoods.builder.UserBuilder;
import com.flmfoods.builder.UserReponseBuilder;
import com.flmfoods.clients.OrderClient;
import com.flmfoods.dao.UserRepository;
import com.flmfoods.exceptions.UserNotFoundException;
import com.flmfoods.model.User;
import com.flmfoods.requestDto.OrderRequestDto;
import com.flmfoods.requestDto.UserRequestDto;
import com.flmfoods.responseDto.OrderResponseDto;
import com.flmfoods.responseDto.UserResponseDto;
import com.flmfoods.service.UserService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

	public final OrderClient orderClient;

	public final RestTemplate restTemplate;

	public UserServiceImpl(OrderClient orderClient, RestTemplate restTemplate, UserRepository userRepository) {

		this.orderClient = orderClient;
		this.restTemplate = restTemplate;
		this.userRepository = userRepository;
	}

	@Override
	public ResponseEntity<OrderResponseDto> placeOrderfromUser(OrderRequestDto orderRequestDto) {

		ResponseEntity<OrderResponseDto> placedOrder = orderClient.placeOrder(orderRequestDto);

		return placedOrder;

//	 ResponseEntity<OrderResponseDto> fromRestTemplate = restTemplate.postForEntity("http://OrderManagement/orders/placeOrder", orderRequestDto, OrderResponseDto.class);
//
//	 return fromRestTemplate;

	}
	
	@Override
	public ResponseEntity<String> cancelOrder(long orderId) {
		
		 // restTemplate.delete("http://OrderManagement/orders/cancelOrder/{orderId}", orderId);
		
		//return "order deleted Successfully..";
		  
		ResponseEntity<String> cancelOrder = orderClient.cancelOrder(orderId);
		  
		  return cancelOrder;
	}

//	@Override
//	public ResponseEntity<String> provideRating(long orderId, String deliveryRating, String itemRating,
//			String restaurantRating) {
//		
//		return orderClient.provideRating(deliveryRating, itemRating, restaurantRating, orderId);
//	}

	@Override
	@CircuitBreaker(name="OrderManagementCircuitBreaker", fallbackMethod = "getOrderFallback")
	public ResponseEntity<OrderResponseDto> getOrder(long orderId) {
		
		ResponseEntity<OrderResponseDto> orderResponse = orderClient.getOrder(orderId);
		
		return orderResponse;
	}

	public ResponseEntity<OrderResponseDto> getOrderFallback(long orderId, Throwable throwable){
		
		 OrderResponseDto orderResponseDto = OrderResponseDto.builder()
				.status("FALLBACK")
				.orderId(orderId)
				.build();
		 
		 return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).header("X-Error-Message", "OrderService is currently not available, please try again after sometime")
				 .header("X-Error-Reason",  throwable != null ? throwable.getClass().getSimpleName() : "UNKNOWN") //optional
				 .body(orderResponseDto);
	}

	@Override
	public ResponseEntity<List<OrderResponseDto>> getAllOrders(long userId) {
		
		User user = userRepository.findById(userId)
		.orElseThrow(()-> new UserNotFoundException("no user found with the Id : "+userId));
		
		return orderClient.getAllOrders(user.getUserId());
	
	}

	@Override
	public List<UserResponseDto> getAllUsers() {
		
		List<User> allUsers = userRepository.findAll();
		List<UserResponseDto> userReponseDtos = new ArrayList<>();
		allUsers.forEach(user->{
			UserResponseDto userReponseBuilderFromUser = UserReponseBuilder.UserReponseBuilderFromUser(user);
			userReponseDtos.add(userReponseBuilderFromUser);
		});
		
		return userReponseDtos;
	}

	@Override
	public UserResponseDto registerUser(UserRequestDto userRequestDto) {
		
		User user = UserBuilder.buildUserFromUserRequestDto(userRequestDto);
		
		User savedUser = userRepository.save(user);
		
		return UserReponseBuilder.UserReponseBuilderFromUser(savedUser);
	}

	@Override
	public String deleteOrders(long userId) {
		
		return orderClient.deleteOrders(userId);
		
	}
}
