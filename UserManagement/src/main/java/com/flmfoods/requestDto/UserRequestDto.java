package com.flmfoods.requestDto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestDto {

	private String userName;

	private String userphoneNumber;

	private String userEmail;

	private String password;

	private List<UserAddressRequestDto> userAddressRequestDto;

}
