package com.example.project.service;

import com.example.project.model.Product;
import com.example.project.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ProductService {

	private final ProductRepository productRepository;

	public ProductService(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}

	public List<Product> getAll() {
		return productRepository.findAll();
	}

	public Product getById(Long id) {
		return productRepository.findById(id)
				.orElseThrow(() -> new NoSuchElementException("Product not found: " + id));
	}

	public Product create(Product product) {
		Long id = productRepository.create(product);
		product.setId(id);
		return product;
	}

	public Product update(Long id, Product product) {
		int updated = productRepository.update(id, product);
		if (updated == 0) {
			throw new NoSuchElementException("Product not found: " + id);
		}
		product.setId(id);
		return product;
	}

	public void delete(Long id) {
		int deleted = productRepository.delete(id);
		if (deleted == 0) {
			throw new NoSuchElementException("Product not found: " + id);
		}
	}
}


