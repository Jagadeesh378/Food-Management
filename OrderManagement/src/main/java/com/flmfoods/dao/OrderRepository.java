package com.flmfoods.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flmfoods.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long>{

	List<Order> findAllByUserId(Long userId);
	
	void deleteAllByUserId(Long userId);

	boolean existsByUserId(long userId);
	
//	@Query(value = "SELECT * FROM orders WHERE user_id = :userId", nativeQuery = true)
//	List<Order> findAllByUsingUserId(@Param("userId") Long userId);
	
}
