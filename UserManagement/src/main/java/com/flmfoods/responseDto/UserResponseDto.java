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
public class UserResponseDto {

	private long userId;

	private String userName;

	private String userphoneNumber;

	private String userEmail;

	private List<UserAddressResponseDto> userAddressResponseDto;
}
