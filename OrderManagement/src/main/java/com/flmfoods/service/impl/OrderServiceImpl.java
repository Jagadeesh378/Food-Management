package com.flmfoods.service.impl;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.flmfoods.builder.BuildOrderResponseDto;
import com.flmfoods.builder.OrderBuilder;
import com.flmfoods.clients.RestaurantClient;
import com.flmfoods.dao.OrderRepository;
import com.flmfoods.exceptions.OrderNotFoundException;
import com.flmfoods.model.Order;
import com.flmfoods.orderResponseDto.OrderItemResponseDto;
import com.flmfoods.orderResponseDto.OrderResponseDto;
import com.flmfoods.requestDto.OrderRequestDto;
import com.flmfoods.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService {

	public final OrderRepository orderRepository;

	public final RestTemplate restTemplate;
	
	public final RestaurantClient restaurantClient;
	
//	public final DeliveryClient deliveryClient;

	public OrderServiceImpl(OrderRepository orderRepository, RestTemplate restTemplate,RestaurantClient restaurantClient) {
		this.orderRepository = orderRepository;
		this.restTemplate = restTemplate;
		this.restaurantClient = restaurantClient;
	//	this.deliveryClient = deliveryClient;
	}

	@Override
	public OrderResponseDto placeOrder(OrderRequestDto orderRequestDto) {

		Order order = OrderBuilder.buildOrderFromOrderRequestDto(orderRequestDto);
		
		String rName = getRestaurantName(order);
		
		Order savedOrder = orderRepository.save(order);

		OrderResponseDto orderReponseFromOrder = BuildOrderResponseDto.buildOrderReposeFromOrder(savedOrder);

		String restaurantName = getRestaurantName(savedOrder);
		
		orderReponseFromOrder.setRestaurantName(restaurantName);
		
		setItemName(savedOrder, orderReponseFromOrder);

		return orderReponseFromOrder;
	}

	private void setItemName(Order savedOrder, OrderResponseDto orderReponseFromOrder) {
		for(OrderItemResponseDto orderItemResponse: orderReponseFromOrder.getOrderItemsResponseDto()) {
			
			String itemName = getItemName(savedOrder.getRestaurantId(), orderItemResponse.getItemId());
			
				orderItemResponse.setItemName(itemName);
		}
	}

	private String getRestaurantName(Order savedOrder) {
		
		//using restTemplate
	//	String restaurantName = restTemplate.getForObject("http://RestaurantManagement/restaurants/name/" + savedOrder.getRestaurantId(), String.class);
		//earlier we have used restTemplate.getForObject("http://localhost:8002/restaurants/name) - as url now no need of Url directly we can use the Service name as we placed property
		
		//using FeignClient
		 return restaurantClient.getRestaurantName(savedOrder.getRestaurantId());
		
		
	}

	public String getItemName(long restaurantId, long itemId) {

//		String itemName = restTemplate.getForObject(
//				"http://RestaurantManagement/restaurants/itemName/" + restaurantId + "/" + itemId, String.class);
		
		 return restaurantClient.getItemName(restaurantId, itemId);
	}

	@Override
	public ResponseEntity<OrderResponseDto> updateOrder(long orderId, String status) {
		
		Order order = orderRepository.findById(orderId)
		.orElseThrow(()->new OrderNotFoundException("no orderFound with id :"+orderId));
		
		order.setStatus(status);
		
		Order savedOrder = orderRepository.save(order);
		
		OrderResponseDto orderReposeFromOrder = BuildOrderResponseDto.buildOrderReposeFromOrder(savedOrder);
		
		orderReposeFromOrder.setRestaurantName(getRestaurantName(savedOrder));
		
		setItemName(savedOrder, orderReposeFromOrder);
		
		return ResponseEntity.ok(orderReposeFromOrder);
		
	}

	@Override
	public ResponseEntity<OrderResponseDto> getOrder(long orderId) {
		
	       Order order = orderRepository.findById(orderId)
	       .orElseThrow(()-> new OrderNotFoundException("No order found with the Id: "+orderId));
	       
	        OrderResponseDto orderReposeFromOrder = BuildOrderResponseDto.buildOrderReposeFromOrder(order);
	        
	       orderReposeFromOrder.setRestaurantName(getRestaurantName(order));
	        
	        setItemName(order, orderReposeFromOrder);
	
	      return ResponseEntity.ok(orderReposeFromOrder);
	}

	@Override
	public String cancelOrder(long orderId) {
		
		Order order = orderRepository.findById(orderId)
		.orElseThrow(()-> new OrderNotFoundException("no Order Found wiht Id: "+orderId));
		
		orderRepository.delete(order);
		
		return "order Deleted Successfully"+orderId;
		
	}

//	@Override
//	public ResponseEntity<String> provideRating(long orderId, String deliveryRating, String itemRating,
//			String restaurantRating) {
//		
//		Order order = orderRepository.findById(orderId)
//		.orElseThrow(()-> new OrderNotFoundException("No order Found with the Id :"+orderId));
//		
//		if(deliveryRating!=null) {
//		
//			deliveryClient.provideDeliveryRating(orderId, deliveryRating);
//		}
//			
//		long restaurantId = order.getRestaurantId();
//		
//		if(restaurantRating!=null) {
//			restaurantClient.provideRating(restaurantId,restaurantRating);
//		}
//	
//		
//		List<OrderItem> orderItems = order.getOrderItems();
//		
//		return null;
//	}

//	@Cacheable(value="orders")
	@Override
	public List<OrderResponseDto> getAllUserOrders(long userId) {
		
		List<Order> orders = orderRepository.findAllByUserId(userId);
		
//		List<OrderResponseDto> allOrderReponse = new ArrayList<>();
//		
//		orders.forEach(order->{
//		OrderResponseDto orderReposeFromOrder = BuildOrderResponseDto.buildOrderReposeFromOrder(order);
//		
//		allOrderReponse.add(orderReposeFromOrder);
//		});
//		
//		return allOrderReponse;
		
		return orders
				.stream()
				.map(order->{
					 OrderResponseDto orderReposeFromOrder = BuildOrderResponseDto.buildOrderReposeFromOrder(order);
					
					 orderReposeFromOrder.setRestaurantName(getRestaurantName(order));
						
						setItemName(order, orderReposeFromOrder);
						
						return orderReposeFromOrder;
					
				}).toList();
	}

	@Override
	public String deleteOrders(long userId) {
		
		List<Order> orders = orderRepository.findAllByUserId(userId);
			
		if (orders == null || orders.isEmpty()) {
		    throw new OrderNotFoundException("No orders found for userId: " + userId);
		}else {
		
			orderRepository.deleteAllByUserId(userId);
			return "orders deleted Successfully";
		}				
	}
}
