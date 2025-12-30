package com.flmfoods.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="user_address")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserAddress {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long userAddressId;

    private String doorNumber;
    
    private String street;
    
    private String landmark;
    
    private String city;
    
    private String district;
    
    private String state;
    
    private String pincode;
    
    private String addressType; // home or work

    @ManyToOne()
    @JoinColumn(name = "user_id")
    private User user;

	public UserAddress(String doorNumber, String street, String landmark, String city, String district, String state,
			String pincode, String addressType, User user) {
		super();
		this.doorNumber = doorNumber;
		this.street = street;
		this.landmark = landmark;
		this.city = city;
		this.district = district;
		this.state = state;
		this.pincode = pincode;
		this.addressType = addressType;
		this.user = user;
	}

	
	

	
}
