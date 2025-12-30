package com.flmfoods.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.flmfoods.requestDto.RestaurantRequestDto;
import com.flmfoods.responseDto.RestaurantCreateResponseDto;

@FeignClient(name="RestaurantManagement")
public interface RestaurantClient {

	@PostMapping("/restaurants/add")
	public ResponseEntity<RestaurantCreateResponseDto> addRestarurant(@RequestBody RestaurantRequestDto restaurantRequestDto);

}
