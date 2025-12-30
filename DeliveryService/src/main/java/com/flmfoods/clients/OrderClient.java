package com.flmfoods.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import com.flmfoods.responseDto.OrderResponseDto;

@FeignClient(name="OrderManagement")
public interface OrderClient {

	@GetMapping("/orders/getOrder/{orderId}")
	public ResponseEntity<OrderResponseDto> getOrder(@PathVariable(name="orderId") long orderId);
	
	@PutMapping("/updateorder/{orderId}/{status}")
	public ResponseEntity<OrderResponseDto> updateOrder(@PathVariable(name="orderId") long orderId, @PathVariable(name="status") String status);
}