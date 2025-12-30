package com.flmfoods.builder;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;

import com.flmfoods.model.Address;
import com.flmfoods.model.Item;
import com.flmfoods.model.Restaurant;
import com.flmfoods.responseDto.AddressResponseDto;
import com.flmfoods.responseDto.ItemResponseDto;
import com.flmfoods.responseDto.RestaurantResponseDto;

public class RestaurantDtoBuilder {

	
	public static RestaurantResponseDto  buildRestaurantResponseDtoFromRestaurant(Restaurant restaurant) {
		
	   return RestaurantResponseDto.builder()
		.restaurantId(restaurant.getRestaurantId())
		.restaurantName(restaurant.getRestaurantName())
		.phoneNum(restaurant.getPhoneNumber())
		.rating(restaurant.getRating())
		.addressResponseDto(buildAddressResponseDtoFromRestaurantAddress(restaurant.getAddress()))
		.itemResponseDtoList(buildItemResponseDtoFromRestaurantItems(restaurant.getItems()))
		.build();
	}
	
	public static AddressResponseDto buildAddressResponseDtoFromRestaurantAddress(Address address) {
		
		AddressResponseDto addressResponseDto = new AddressResponseDto();
		
		BeanUtils.copyProperties(address, addressResponseDto);
		
		return addressResponseDto;
	}
	
	public static List<ItemResponseDto> buildItemResponseDtoFromRestaurantItems(List<Item> items){
		
		List<ItemResponseDto> itemResponseDtos = new ArrayList<>();
		
		for(Item item : items) {
			
			ItemResponseDto itemResponseDto = new ItemResponseDto();
			
			BeanUtils.copyProperties(item, itemResponseDto);
			
			itemResponseDtos.add(itemResponseDto);
		}
		
		return itemResponseDtos;
		
	}
	
	
}
