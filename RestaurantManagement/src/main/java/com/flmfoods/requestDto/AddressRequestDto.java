package com.flmfoods.requestDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddressRequestDto {

	private String landMark;

	private String city;

	private String pincode;

	private String state;

}
