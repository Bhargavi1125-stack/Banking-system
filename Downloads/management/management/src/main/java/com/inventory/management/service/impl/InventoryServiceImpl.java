package com.inventory.management.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventory.management.entity.Product;
import com.inventory.management.exception.InvalidInputException;
import com.inventory.management.exception.ResourceNotFoundException;
import com.inventory.management.repository.ProductRepository;
import com.inventory.management.service.InventoryService;
@Service
public class InventoryServiceImpl implements InventoryService {

    @Autowired
    private ProductRepository productRepository;

    
    @Override
    public Product increaseStock(Long productId, int quantity) {

        if (quantity <= 0) {
            throw new InvalidInputException("Quantity must be greater than 0");
        }

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        product.setQuantity(product.getQuantity() + quantity);

        return productRepository.save(product);
    }
    
    @Override
    public Product decreaseStock(Long productId, int quantity) {

        if (quantity <= 0) {
            throw new InvalidInputException("Quantity must be greater than 0");
        }

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        if (product.getQuantity() - quantity < 0) {
            throw new InvalidInputException("Stock cannot go below zero");
        }

        product.setQuantity(product.getQuantity() - quantity);

        return productRepository.save(product);
    }
    @Override
    public List<Product> getLowStockProducts() {

        return productRepository.findAll()
                .stream()
                .filter(p -> p.getQuantity() < 5)
                .collect(Collectors.toList());
    }
}