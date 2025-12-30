package com.flmfoods.service.service.impl;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.flmfoods.clients.OrderClient;
import com.flmfoods.clients.RestaurantClient;
import com.flmfoods.dao.DeliveryAssignmentRepository;
import com.flmfoods.dao.DeliveryRepository;
import com.flmfoods.exceptions.DeliveryAssignmentNotFound;
import com.flmfoods.model.DeliveryAssignment;
import com.flmfoods.model.DeliveryPerson;
import com.flmfoods.requestDto.RestaurantRequestDto;
import com.flmfoods.responseDto.OrderResponseDto;
import com.flmfoods.responseDto.RestaurantCreateResponseDto;
import com.flmfoods.service.Deliveryservices;

@Service
public class DeliveryServiceImpl implements Deliveryservices{
	
	public final DeliveryRepository deliveryRepository;
	
	public final RestTemplate restTemplate;
	
	public final RestaurantClient restaurantClient;
	
	public final OrderClient orderClient;
	
	public final DeliveryAssignmentRepository deliveryAssignmentRepository;
	
	public DeliveryServiceImpl(DeliveryRepository deliveryRepository,RestTemplate restTemplate, RestaurantClient restaurantClient, OrderClient orderClient,DeliveryAssignmentRepository deliveryAssignmentRepository) {
		
		this.deliveryRepository = deliveryRepository;
		this.restTemplate = restTemplate;
		this.restaurantClient = restaurantClient;
		this.orderClient = orderClient;
		this.deliveryAssignmentRepository = deliveryAssignmentRepository;
	}

	@Override
	public ResponseEntity<OrderResponseDto> updateOrder(long orderId, String status) {
		
	//	restTemplate.put("http://localhost:8084/orders/getOrder/"+orderId+"/"+status, status);
		
		//ResponseEntity<OrderResponseDto> orderResponseDto = restTemplate.exchange("http://OrderManagement/orders/updateorder/"+orderId+"/"+status, HttpMethod.PUT,null,OrderResponseDto.class);
		
		ResponseEntity<OrderResponseDto> orderResponseDto = orderClient.updateOrder(orderId, status);
		
		//(url,type of method,requestBody(if anything),Return type class)
		
		return orderResponseDto;
	}

	@Override
	public ResponseEntity<RestaurantCreateResponseDto> addRestaurant(RestaurantRequestDto restaurantRequestDto) {
		
	   return restaurantClient.addRestarurant(restaurantRequestDto);
	}

	@Override
	public ResponseEntity<OrderResponseDto> getOrder(long orderId) {
		
		return orderClient.getOrder(orderId);
	}

	@Override
	public String provideRating(long orderId, String rating) {
	
	DeliveryAssignment deliveryAssignement = deliveryAssignmentRepository.findByOrderId(orderId)
			.orElseThrow(()-> new DeliveryAssignmentNotFound("No deliveryAssignement found with orderId"+orderId));
	
	DeliveryPerson person = deliveryAssignement.getDeliveryPerson();
	
	person.setRating(rating);
	
	deliveryRepository.save(person);
		
		return "Thankyou for Rating DeliveryPerson: "+rating;
	}
}
