package com.flmfoods.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "items")
@Builder
public class Item {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long itemId;

	private String itemName;

	private String itemPrice;

	private String itemRating;

	private boolean isItemAvailable;

	private String itemCatagory;

	private String itemtype;

	public Item(String itemName, String itemPrice, String itemRating, boolean isItemAvailable, String itemCatagory,
			String itemtype) {
		super();
		this.itemName = itemName;
		this.itemPrice = itemPrice;
		this.itemRating = itemRating;
		this.isItemAvailable = isItemAvailable;
		this.itemCatagory = itemCatagory;
		this.itemtype = itemtype;
	}

}
