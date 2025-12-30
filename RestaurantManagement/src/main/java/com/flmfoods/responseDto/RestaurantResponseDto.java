package com.flmfoods.responseDto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RestaurantResponseDto {

	private long restaurantId;

	private String restaurantName;

	private String phoneNum;

	private String rating;

	private AddressResponseDto addressResponseDto;

	private List<ItemResponseDto> itemResponseDtoList;

}
