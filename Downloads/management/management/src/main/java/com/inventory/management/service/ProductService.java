package com.inventory.management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.inventory.management.entity.Product;
import com.inventory.management.exception.BadRequestException;
import com.inventory.management.exception.ResourceNotFoundException;
import com.inventory.management.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;

  
    public Product addProduct(Product product) {

       
        if (product.getPrice() <= 0) {
            throw new BadRequestException("Price must be greater than zero");
        }

       
        repository.findByName(product.getName())
                .ifPresent(p -> {
                    throw new BadRequestException("Product with this name already exists");
                });

        return repository.save(product);
    }

   
    public Product updateProduct(Long id, Product updatedProduct) {

        Product product = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        product.setName(updatedProduct.getName());
        product.setCategory(updatedProduct.getCategory());
        product.setPrice(updatedProduct.getPrice());
        product.setQuantity(updatedProduct.getQuantity());

        return repository.save(product);
    }

   
    public Product getProduct(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
    }

   
    public List<Product> getAllProducts() {
        return repository.findAll();
    }
    
    public Product increaseStock(Long id, int qty) {

        if (qty <= 0) {
            throw new BadRequestException("Quantity must be greater than zero");
        }

        Product product = repository.findById(id)
                .orElseThrow(() -> new  ResourceNotFoundException("Product not found"));

        product.setQuantity(product.getQuantity() + qty);
        return repository.save(product);
    }
    
    public Product decreaseStock(Long id, int qty) {

        if (qty <= 0) {
            throw new BadRequestException("Quantity must be greater than zero");
        }

        Product product = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        if (product.getQuantity() < qty) {
            throw new BadRequestException("Stock cannot go below zero");
        }

        product.setQuantity(product.getQuantity() - qty);
        return repository.save(product);
    }
    
    public List<Product> getLowStockProducts() {
        return repository.findByQuantityLessThan(5);
    }
}
