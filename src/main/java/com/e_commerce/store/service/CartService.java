package com.e_commerce.store.service;

import java.util.List;

import com.e_commerce.store.entity.Cart;

public interface CartService {
	
	public Cart saveCart(Long productId, Long userId);
	
	public List<Cart> getCartsByUser(Long userId);
	
	public Long getCounterCart(Long userId);

	public Boolean updateCartQuantity(String symbol, Long cartId);
	
}
