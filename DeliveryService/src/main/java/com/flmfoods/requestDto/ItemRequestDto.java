package com.flmfoods.requestDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemRequestDto {
  
    private String itemName;
	
	private String itemPrice;
	
	private String itemCatagory;
	
	private String itemtype;
	
}
