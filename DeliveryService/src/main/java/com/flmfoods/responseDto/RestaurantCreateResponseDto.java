package com.flmfoods.responseDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantCreateResponseDto {

	private long restaurantId;
	
	private String restaurantName;
}
