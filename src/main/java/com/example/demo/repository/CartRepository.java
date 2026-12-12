package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

	import com.example.demo.entity.Cart;

public interface CartRepository extends JpaRepository< Cart , Long >
{
	List <Cart> findByUserId(
			Long userId);
	
	Optional <Cart> findByUserIdAndProductId(
	
	Long userId,
	Long productId);
}
