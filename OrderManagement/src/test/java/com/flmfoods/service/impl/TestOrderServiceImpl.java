package com.flmfoods.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.flmfoods.dao.OrderRepository;
import com.flmfoods.model.Order;
import com.flmfoods.model.OrderItem;
import com.flmfoods.orderResponseDto.OrderResponseDto;
import com.flmfoods.requestDto.OrderItemRequestDto;
import com.flmfoods.requestDto.OrderRequestDto;

@ExtendWith(MockitoExtension.class)
public class TestOrderServiceImpl {

	OrderServiceImpl orderServiceImpl;

	@Mock
	OrderRepository repository;
	
	@BeforeEach
	public void setUp() {
		orderServiceImpl = new OrderServiceImpl(repository, null, null);
	}

	@Test // this will fail as we need Restaurant Name from Restaurant Service
	public void testPlaceOrderSuccess() {

		OrderRequestDto orderRequestDto = new OrderRequestDto();

		//orderRequestDto.setRestaurantId(1);
		orderRequestDto.setUserId(1);
		orderRequestDto.setPrice("500");

		List<OrderItemRequestDto> orderItemRequestDto = new ArrayList<>();

		OrderItemRequestDto orderItemrequest = new OrderItemRequestDto();

		orderItemrequest.setItemId(1);
		orderItemrequest.setQuantity("1");

		orderItemRequestDto.add(orderItemrequest);

		orderRequestDto.setOrderItemsRequestDto(orderItemRequestDto);

		Order order = new Order();

		order.setOrderId(1);
		order.setOrderPrice("500");
		order.setOrderItems(null);
		
		List<OrderItem> orderItems = new ArrayList<>();
		
		OrderItem orderitem = new OrderItem();
		
		orderitem.setItemId(1);
		orderitem.setOrderItemId(1);
		orderitem.setQuantity("1");
		
		orderItems.add(orderitem);
		
		order.setOrderItems(orderItems);
		
		when(repository.save(any(Order.class))).thenReturn(order);

		OrderResponseDto placeOrder = orderServiceImpl.placeOrder(orderRequestDto);

		assertNotNull(placeOrder);
		assertEquals(1, placeOrder.getOrderId());
		assertEquals("500", placeOrder.getPrice());

	}

}
