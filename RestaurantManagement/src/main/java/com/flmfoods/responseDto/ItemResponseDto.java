package com.flmfoods.responseDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ItemResponseDto {
	
	private long itemId;
	
	private String itemName;

	private String itemPrice;

	private String itemRating;

	private boolean isItemAvailable;

	private String itemCatagory;

	private String itemtype;

}
