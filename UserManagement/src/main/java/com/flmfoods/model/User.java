package com.flmfoods.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long userId;
	
	private String userName;
	
	private String userphoneNumber;
	
	private String userEmail;
	
	private String password;
	
	@OneToMany(cascade = CascadeType.ALL)
	private List<UserAddress> userAddress;

	public User(String userName, String userphoneNumber, String userEmail, String password,
			List<UserAddress> userAddress) {
		super();
		this.userName = userName;
		this.userphoneNumber = userphoneNumber;
		this.userEmail = userEmail;
		this.password = password;
		this.userAddress = userAddress;
	}
	
}
