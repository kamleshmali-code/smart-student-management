package com.e_commerce.store.service;

import java.util.List;
import java.util.Optional;

import org.springframework.web.multipart.MultipartFile;

import com.e_commerce.store.entity.Category;
import com.e_commerce.store.entity.Product;

public interface ProductService {

	public Product saveProduct(Product product);

	//boolean existCategory(String categoryName);

	public List<Product> getAllProducts();

	public Boolean deleteProduct(long id);

	public Optional<Product> findById(long id);

	public Product getProductById(long id);
	
	public Product updateProductById(Product product, MultipartFile file);
	
	List<Product> findAllActiveProducts(String category);
}
