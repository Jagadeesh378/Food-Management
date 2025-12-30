package com.flmfoods.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.flmfoods.model.Item;

public interface ItemRepository extends JpaRepository<Item, Long> {

	@Query(value="select * from items where restaurant_id = :id1 and item_id = :id2", nativeQuery = true)
	Item findByRestaruantIdAndItemID(@Param("id1") long restarurantId, @Param("id2") long itemId);
}
