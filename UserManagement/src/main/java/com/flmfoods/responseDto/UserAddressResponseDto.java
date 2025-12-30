package com.flmfoods.responseDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserAddressResponseDto {

	private long userAddressId;

    private String doorNumber;
    
    private String street;
    
    private String landmark;
    
    private String city;
    
    private String district;
    
    private String state;
    
    private String pincode;
    
    private String addressType;
}
