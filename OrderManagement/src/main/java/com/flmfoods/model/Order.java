package com.flmfoods.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long orderId;
	
	private String status;
	
	private String orderPrice;
	
	private long restaurantId;
	
	private long userId;
	
	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name="orderId")
	private List<OrderItem> orderItems;

	public Order(String status, String orderPrice, long restaurantId, long userId, List<OrderItem> orderItems) {
		super();
		this.status = status;
		this.orderPrice = orderPrice;
		this.restaurantId = restaurantId;
		this.userId = userId;
		this.orderItems = orderItems;
	}

	

}
