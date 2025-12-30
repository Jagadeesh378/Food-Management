package com.flmfoods.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.flmfoods.clients.RestaurantClient;
import com.flmfoods.dao.DeliveryRepository;
import com.flmfoods.requestDto.AddressRequestDto;
import com.flmfoods.requestDto.ItemRequestDto;
import com.flmfoods.requestDto.RestaurantRequestDto;
import com.flmfoods.responseDto.RestaurantCreateResponseDto;
import com.flmfoods.service.service.impl.DeliveryServiceImpl;

@ExtendWith(MockitoExtension.class)
public class DeliveryServiceImplTest {

	@Mock
	DeliveryRepository deliveryRepository;
	
	DeliveryServiceImpl deliveryServiceImpl;
	
	@Mock
	 RestaurantClient restaurantClient;
	
	@BeforeEach
	public void setUp() {
		deliveryServiceImpl = new DeliveryServiceImpl(deliveryRepository, null, null, null, null);
	}
	
	@Test
	public void updateOrderTest() {
		
		 AddressRequestDto addressRequestDto = new AddressRequestDto();
		 addressRequestDto.setCity("Hyderbad");
		 addressRequestDto.setLandMark("Gachibowli");
		 List<ItemRequestDto> itemRequestDtoList = new ArrayList<>();
		 ItemRequestDto itemRequestDto = new ItemRequestDto();
		 itemRequestDto.setItemCatagory("Non-veg");
		 itemRequestDto.setItemName("Biryani");
		 itemRequestDto.setItemPrice("300");
		 itemRequestDto.setItemtype("Non-veg");
		 
		 itemRequestDtoList.add(itemRequestDto);
		
		RestaurantRequestDto restaurantRequestDto = new RestaurantRequestDto();
		restaurantRequestDto.setRestaurantName("Foodies");
		restaurantRequestDto.setPhoneNum("7893008808");
		restaurantRequestDto.setAddressRequestDto(addressRequestDto);
		restaurantRequestDto.setItemRequestDtoList(itemRequestDtoList);
		
		RestaurantCreateResponseDto restaurantRespone = new RestaurantCreateResponseDto();
		
		restaurantRespone.setRestaurantName("Foodies");
		
	ResponseEntity<RestaurantCreateResponseDto> responseEntityRestauntResponse = new ResponseEntity<>(restaurantRespone, HttpStatus.OK);
		
		when(restaurantClient.addRestarurant(restaurantRequestDto)).thenReturn(responseEntityRestauntResponse);
		
		ResponseEntity<RestaurantCreateResponseDto> restaurantresponse = deliveryServiceImpl.addRestaurant(restaurantRequestDto);
		
		assertNotNull(restaurantresponse);
		assertEquals("Foodies", restaurantresponse.getBody().getRestaurantName());
		
		
	}
}
