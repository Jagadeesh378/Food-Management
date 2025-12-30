package com.flmfoods.requestDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class UserAddressRequestDto {

	private String doorNo;

	private String street;

	private String landmark;

	private String city;

	private String district;

	private String state;

	private String pincode;

	private String addressType;

}
