package com.flmfoods.builder;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;

import com.flmfoods.model.Order;
import com.flmfoods.model.OrderItem;
import com.flmfoods.requestDto.OrderItemRequestDto;
import com.flmfoods.requestDto.OrderRequestDto;

public class OrderBuilder {

	public static Order buildOrderFromOrderRequestDto(OrderRequestDto orderRequestDto) {

		 Order order = Order.builder().status("Ordered..")
				.orderPrice(orderRequestDto.getPrice())
				.restaurantId(orderRequestDto.getRestaurantId())
				.userId(orderRequestDto.getUserId())
				.orderItems(buildOrderItemFromOrderItemRequestDto(orderRequestDto.getOrderItemsRequestDto()))
				.build();
		 
		 return order;

	}

	public static List<OrderItem> buildOrderItemFromOrderItemRequestDto(
			List<OrderItemRequestDto> orderItemsRequestDto) {

		List<OrderItem> orderItems = new ArrayList<>();

		for (OrderItemRequestDto orderItemRequestDto : orderItemsRequestDto) {

			OrderItem orderItem = new OrderItem();
			BeanUtils.copyProperties(orderItemRequestDto, orderItem);
			orderItems.add(orderItem);

		}
		return orderItems;
	}

}
