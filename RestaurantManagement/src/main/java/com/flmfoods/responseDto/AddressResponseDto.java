package com.flmfoods.responseDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddressResponseDto {
	
	private long addressId;

	private String landMark;
	
	private String city;
	
	private String pincode;
	
	private String state;
}
