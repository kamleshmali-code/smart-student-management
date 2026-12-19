package com.e_commerce.store.service;

import com.e_commerce.store.entity.ProductOrder;
import com.e_commerce.store.entity.ProductOrderRequest;

public interface ProductOrderService {
	
	public ProductOrder saveProductOrder(Long id, ProductOrderRequest productOrderRequest);
}
