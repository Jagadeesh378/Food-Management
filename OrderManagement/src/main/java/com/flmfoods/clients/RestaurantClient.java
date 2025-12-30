package com.flmfoods.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name="RestaurantManagement")
public interface RestaurantClient {

	@GetMapping("/restaurants/name/{restaurantId}")
	public String getRestaurantName(@PathVariable(name="restaurantId") long restaurantId);
	
	@GetMapping("/restaurants/itemName/{restaurantId}/{itemId}")
	public String getItemName(@PathVariable(name="restaurantId") long restaurantId ,@PathVariable(name="itemId") long itemId);

//	@PostMapping("/provideRating/{restaurantId}")
//	public String provideRating(long restaurantId, String restaurantRating);
	
}
