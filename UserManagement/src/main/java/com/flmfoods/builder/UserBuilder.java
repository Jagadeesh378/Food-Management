package com.flmfoods.builder;

import java.util.List;

import org.springframework.beans.BeanUtils;
import com.flmfoods.model.User;
import com.flmfoods.model.UserAddress;
import com.flmfoods.requestDto.UserAddressRequestDto;
import com.flmfoods.requestDto.UserRequestDto;

public class UserBuilder {

	public static User buildUserFromUserRequestDto(UserRequestDto userRequestDto) {
		
		return User.builder()
		.userName(userRequestDto.getUserName())
		.userEmail(userRequestDto.getUserEmail())
		.userphoneNumber(userRequestDto.getUserphoneNumber())
		.password(userRequestDto.getPassword())
		.userAddress(buildUserAddressFromRequestAddress(userRequestDto.getUserAddressRequestDto()))
		.build();
	}
	
	
	public static List<UserAddress> buildUserAddressFromRequestAddress(List<UserAddressRequestDto> userAddressRequestDto){
		
		
//		List<UserAddress> addresses = new ArrayList<>();
//		
//		userAddressRequestDto.forEach(address->{
//			
//			UserAddress userAddress = new UserAddress();
//			
//			BeanUtils.copyProperties(address, userAddress);
//			
//			addresses.add(userAddress);
//		});
//		
//		return addresses;
		
		 return userAddressRequestDto
		.stream()
		.map(add->{
			return UserAddress.builder()
			.addressType(add.getAddressType())
			.city(add.getCity())
			.district(add.getDistrict())
			.doorNumber(add.getDoorNo())
			.landmark(add.getLandmark())
			.pincode(add.getPincode())
			.state(add.getState())
			.street(add.getStreet())
			.build();	
		}).toList();
		
	}
	
}
