package com.flmfoods.builder;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;

import com.flmfoods.model.User;
import com.flmfoods.model.UserAddress;
import com.flmfoods.responseDto.UserAddressResponseDto;
import com.flmfoods.responseDto.UserResponseDto;

public class UserReponseBuilder {

	public static UserResponseDto UserReponseBuilderFromUser(User user) {
		
		return UserResponseDto.builder()
		.userId(user.getUserId())
		.userName(user.getUserName())
		.userEmail(user.getUserEmail())
		.userphoneNumber(user.getUserphoneNumber())
		.userAddressResponseDto(userAddressResponseBuilder(user.getUserAddress()))
		.build();
	}
	
	public static List<UserAddressResponseDto> userAddressResponseBuilder(List<UserAddress> listOfAddress) {
		
//		List<UserAddressResponseDto> address = new ArrayList<>();
		
//		listOfAddress.forEach(add->{
//			
//			UserAddressResponseDto userAddressResponseDto = new UserAddressResponseDto();
//			
//			BeanUtils.copyProperties(add, userAddressResponseDto);
//			
//			address.add(userAddressResponseDto);
//		});
		
		//	return address;
		
		return listOfAddress
		.stream()
		.map(add -> {
			
			//BeanUtils.copyProperties(add, userAddressResponseDto);
			
			return UserAddressResponseDto.builder()
			.addressType(add.getAddressType())
			.city(add.getCity())
			.district(add.getDistrict())
			.doorNumber(add.getDoorNumber())
			.userAddressId(add.getUserAddressId())
			.state(add.getState())
			.pincode(add.getPincode())
			.landmark(add.getLandmark())
			.street(add.getStreet())
			.build();
		}).toList();

	}
}
