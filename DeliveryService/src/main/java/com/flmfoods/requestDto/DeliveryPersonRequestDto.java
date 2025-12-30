package com.flmfoods.requestDto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryPersonRequestDto {

	private String deliveryPersonName;

	private String aadharNumber;

	private String phoneNumber;

	private String deliveryPersonEmail;

	private boolean isAvailable;
	
	private double rating;
}
