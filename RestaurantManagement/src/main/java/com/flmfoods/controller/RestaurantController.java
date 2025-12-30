package com.flmfoods.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flmfoods.chache.CacheInspectionService;
import com.flmfoods.requestDto.RestaurantRequestDto;
import com.flmfoods.responseDto.RestaurantCreateResponseDto;
import com.flmfoods.responseDto.RestaurantResponseDto;
import com.flmfoods.service.RestaurantService;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {
	
	private final RestaurantService restaurantService;
	
	private final CacheInspectionService cacheInspectionService;
	
	@Autowired
	private Environment environment;
	
	public RestaurantController(RestaurantService restaurantService,CacheInspectionService cacheInspectionService) {

		this.restaurantService = restaurantService;
		
		this.cacheInspectionService = cacheInspectionService;
	}
	
	@Value("${discount.food}")
	public String discount;
	
	@GetMapping("/getDiscount")
	public String getDiscont() {
		return this.discount;
	}

	@PostMapping("/add")
	public ResponseEntity<RestaurantCreateResponseDto> addRestarurant(@RequestBody RestaurantRequestDto restaurantRequestDto) {
		
	    RestaurantCreateResponseDto restarurant = restaurantService.addRestarurant(restaurantRequestDto);
	    
	  return ResponseEntity.status(HttpStatus.CREATED).body(restarurant);
		
	}
	
	@GetMapping("/{restaurantId}")
	public ResponseEntity<RestaurantResponseDto> getRestaurant(@PathVariable(name="restaurantId") long restaurantId){
		
		 RestaurantResponseDto restaurantresponse = restaurantService.getRestaurant(restaurantId);
		 
		return ResponseEntity.ok(restaurantresponse);
		
	}
	
	@GetMapping("/name/{restaurantId}")
	public String getRestaurantName(@PathVariable(name="restaurantId") long restaurantId){
		
		String port = environment.getProperty("local.server.port");
		
		String restaurantName = restaurantService.getRestaurantName(restaurantId);
		
		return restaurantName;
		
	//	return ResponseEntity.ok(restaurantName+port);
		
	}
	
	@GetMapping("/itemName/{restaurantId}/{itemId}")
	public String getItemName(@PathVariable(name="restaurantId") long restaurantId ,@PathVariable(name="itemId") long itemId){
		
		return restaurantService.getItemName(itemId, restaurantId);
		
		//return restaurantService.getItemName(itemId,restaurantId);
	}
	
//	@PostMapping("/order")
//	public ResponseEntity<OrderResponseDto> placeOrder(@RequestBody OrderRequestDto orderRequestDto){
//		
//		return restaurantService.placeOrder(orderRequestDto);
//		
//	}
	
	@PostMapping("/provideRating/{restaurantId}")
	public String provideRating(long restaurantId, String restaurantRating) {
		
		return restaurantService.provideRating(restaurantId, restaurantRating);
		
	}
	
	@GetMapping("/cacheData")
	public void getChacheData() {
		
		cacheInspectionService.handleCache("restaurantId");
	}
	
	@DeleteMapping("deleteRestaurant/{restaurantId}")
	public ResponseEntity<String> deleteRestaurant(@PathVariable(name="restaurantId") long restaurantId){
		
		String deletedMessage = restaurantService.deleteRestaurant(restaurantId);
		
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(deletedMessage);
	}
}
