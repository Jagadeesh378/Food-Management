package com.flmfoods.builder;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.BeanUtils;
import com.flmfoods.model.Address;
import com.flmfoods.model.Item;
import com.flmfoods.model.Restaurant;
import com.flmfoods.requestDto.AddressRequestDto;
import com.flmfoods.requestDto.ItemRequestDto;
import com.flmfoods.requestDto.RestaurantRequestDto;

public class RestaurantBuilder {

	public static Restaurant buildRestaurntFromRequestDto(RestaurantRequestDto restaurantRequestDto) {
		
		return Restaurant.builder()
		.restaurantName(restaurantRequestDto.getRestaurantName())
		.phoneNumber(restaurantRequestDto.getPhoneNum())
		.address(buildAddressAddressRequestDto(restaurantRequestDto.getAddressRequestDto()))
		.items(buildItemsRequestItemDto(restaurantRequestDto.getItemRequestDtoList()))
		.build();	
	}
	
	public static Address buildAddressAddressRequestDto (AddressRequestDto addressRequestDto)
	{
		Address address = new Address();
		
		BeanUtils.copyProperties(addressRequestDto, address);
		
		return address;
	}
	
	public static List<Item> buildItemsRequestItemDto(List<ItemRequestDto> itemRequestDtoList){
		
		List<Item> items=new ArrayList<>();
		
		for(ItemRequestDto itemRequestDto : itemRequestDtoList) {
			
			Item item = Item.builder()
					
			.itemName(itemRequestDto.getItemName())
			
			.itemPrice(itemRequestDto.getItemPrice())
			
			.itemtype(itemRequestDto.getItemtype())
			
			.itemCatagory(itemRequestDto.getItemCatagory())
			
			.build();	
			
			items.add(item);
		}
		return items;
	}
}


