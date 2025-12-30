package com.flmfoods.service.impl;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.flmfoods.builder.RestaurantBuilder;
import com.flmfoods.builder.RestaurantDtoBuilder;
import com.flmfoods.dao.ItemRepository;
import com.flmfoods.dao.RestaurantRepository;
import com.flmfoods.exception.ItemNotFoundException;
import com.flmfoods.exception.RestaurantNotFoundException;
import com.flmfoods.model.Item;
import com.flmfoods.model.Restaurant;
import com.flmfoods.requestDto.RestaurantRequestDto;
import com.flmfoods.responseDto.RestaurantCreateResponseDto;
import com.flmfoods.responseDto.RestaurantResponseDto;
import com.flmfoods.service.RestaurantService;

@Service
public class RestaurantServiceImpl implements RestaurantService {

	
	public final RestaurantRepository restaurantRepository;
	
	public final ItemRepository itemRepository;
	
	public final RestTemplate restTemplate;
	
	public RestaurantServiceImpl(RestaurantRepository restaurantRepository, ItemRepository itemRepository, RestTemplate restTemplate) {
		this.restaurantRepository = restaurantRepository;
		this.itemRepository = itemRepository;
		this.restTemplate = restTemplate;
	}
	
	@Override
	public RestaurantCreateResponseDto addRestarurant(RestaurantRequestDto restaurantRequestDto) {
		
		Restaurant restaturant = RestaurantBuilder.buildRestaurntFromRequestDto(restaurantRequestDto);
		
		Restaurant savedRestaurant = restaurantRepository.save(restaturant);
		
		RestaurantCreateResponseDto restaurantCreateResponseDto = new RestaurantCreateResponseDto(savedRestaurant.getRestaurantId(), savedRestaurant.getRestaurantName());
		
		 return restaurantCreateResponseDto;	
	}

	@Override
	public RestaurantResponseDto getRestaurant(long restaurantId) {
		
		Restaurant restaurant = restaurantRepository.findById(restaurantId)
		.orElseThrow(()-> new RestaurantNotFoundException("no restaurant found using Id" + restaurantId));
		
		RestaurantResponseDto restauratResponse = RestaurantDtoBuilder.buildRestaurantResponseDtoFromRestaurant(restaurant);
		
		return restauratResponse;
		
	}

	@Override
	@Cacheable("restaurantId")
	public String getRestaurantName(long restaurantId) {
		
		Restaurant restaurant = restaurantRepository.findById(restaurantId)
				.orElseThrow(()-> new RestaurantNotFoundException("no restaurant found using Id" + restaurantId));
		
		RestaurantResponseDto restauratResponse = RestaurantDtoBuilder.buildRestaurantResponseDtoFromRestaurant(restaurant);
		
		return restauratResponse.getRestaurantName();
	}
	
	@Override
	public String getItemName(long itemId, long restaurantId){
	
		Item item = itemRepository.findByRestaruantIdAndItemID(restaurantId, itemId);
		
		if(item==null) {
			throw new ItemNotFoundException("no item found with the id: "+itemId);
		}else {
			return item.getItemName();
		}	
	}

	@Override
	public String provideRating(long restaurantId, String restaurantRating) {
		
		Restaurant restaurant = restaurantRepository.findById(restaurantId)
		.orElseThrow(()-> new RestaurantNotFoundException("No restaurant Found with the Id :"+restaurantId));
		
		restaurant.setRating(restaurantRating);
		
		restaurantRepository.save(restaurant);
		
		return "updated the restaurantRating :"+restaurantRating;
	}

	@Override
	public String deleteRestaurant(long restaurantId) {
		
		Restaurant restaurant = restaurantRepository.findById(restaurantId)
		.orElseThrow(()-> new RestaurantNotFoundException("no restaurant found with the id : "+restaurantId));
		
		restaurantRepository.delete(restaurant);
		
		return "restaurant deleted Successfully";
	}

//	@Override
//	public ResponseEntity<OrderResponseDto> placeOrder(OrderRequestDto orderRequestDto) {
//		
////		OrderResponseDto orderResponseDto = restTemplate.postForObject("http://localhost:8004/orders/placeOrder", orderRequestDto, OrderResponseDto.class);
////	return ResponseEntity.status(HttpStatus.CREATED).body(orderResponseDto);
//	
//	return restTemplate.postForEntity("http://OrderManagement/orders/placeOrder", orderRequestDto, OrderResponseDto.class);
//	
//	//FYI we can use both postForEntity & postForObject, PostForObject will return only Object and we need to add the status code Manually and 
//	// postForEntity will return an Entity object with Status code if it exists, no need to add the status code again
//	
//	}

	

}
