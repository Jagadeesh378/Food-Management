package com.flmfoods.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.flmfoods.dao.RestaurantRepository;
import com.flmfoods.model.Address;
import com.flmfoods.model.Item;
import com.flmfoods.model.Restaurant;
import com.flmfoods.requestDto.AddressRequestDto;
import com.flmfoods.requestDto.ItemRequestDto;
import com.flmfoods.requestDto.RestaurantRequestDto;
import com.flmfoods.responseDto.RestaurantCreateResponseDto;
import com.flmfoods.responseDto.RestaurantResponseDto;

@ExtendWith(MockitoExtension.class) // if we are using SpringbootTest it load all the containers, instead of that we
									// can mock the TestClass
public class TestRestaurantServiceImpl {

	@Mock
	RestaurantRepository restaurantRepository;

	@InjectMocks  // most Relavently will use
	RestaurantServiceImpl restaurantService;
	
	@BeforeEach
	public void setUp() {
		
		restaurantService = new RestaurantServiceImpl(restaurantRepository, null, null);  // insted of creating the bean like this we can direct use @InjectMock
	}

	@Test
	public void addRestaurantSuccess() {


		RestaurantRequestDto requestDto = new RestaurantRequestDto();

		requestDto.setRestaurantName("tindam");
		requestDto.setPhoneNum("7896525624");

		AddressRequestDto address = new AddressRequestDto();

		address.setCity("Hyderbad");
		address.setPincode("500032");

		requestDto.setAddressRequestDto(address);

		List<ItemRequestDto> items = new ArrayList<>();

		ItemRequestDto item = new ItemRequestDto();

		item.setItemName("Biryani");
		item.setItemPrice("250");

		items.add(item);

		requestDto.setItemRequestDtoList(items);

		Restaurant restaurant = new Restaurant();
		restaurant.setRestaurantName("tindam");

		when(restaurantRepository.save(any(Restaurant.class))).thenReturn(restaurant);

		RestaurantCreateResponseDto restarurantcreationResponse = restaurantService.addRestarurant(requestDto);

		assertNotNull(restarurantcreationResponse);
		assertEquals("tindam", restarurantcreationResponse.getRestaurantName());

	}

	@Test
	public void testGetRestaurantById() {
		
		Restaurant restaurant = new Restaurant();
		
		restaurant.setRestaurantId(1);
		restaurant.setRestaurantName("tindam");
		
		Address address = new Address();
		
		address.setCity("Hyderbad");
		address.setState("TS");
		
		List<Item> items = new ArrayList<>();
		
		Item item = new Item();
		
		item.setItemCatagory("Biryani's");
		item.setItemName("ChickenBiryani");
		
		items.add(item);
		
		restaurant.setAddress(address);
		restaurant.setItems(items);
		

		when(restaurantRepository.findById(1L)).thenReturn(Optional.of(restaurant));
		
		RestaurantResponseDto restaurantresponse = restaurantService.getRestaurant(1);
		
		assertNotNull(restaurantresponse);
		assertEquals(1, restaurantresponse.getRestaurantId());
		assertEquals("tindam", restaurantresponse.getRestaurantName());
	}
	
	@Test
	public void testGetRestaurantName() {
		
		Restaurant restaurant = new Restaurant();
		
		restaurant.setRestaurantId(1);
		restaurant.setRestaurantName("Foodies");
		
		Address address = new Address();
		
		address.setAddressId(1);
		address.setCity("hyderbad");
		address.setPincode("500032");
		
		List<Item> items = new ArrayList<>();
		
		Item item = new Item();
		
		item.setItemId(1);
		item.setItemName("Biryani");
		item.setItemPrice("500");
		
		items.add(item);
		
		when(restaurantRepository.findById(1L)).thenReturn(Optional.of(restaurant));
		
		String restaurantName = restaurantService.getRestaurantName(1);
		
		assertNotNull(restaurantName);
		
		assertEquals("Foodies", restaurantName);
	}

}
