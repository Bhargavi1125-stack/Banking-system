package com.inventory.management.service;

import java.util.List;

import com.inventory.management.entity.Product;

public interface InventoryService {
	  Product increaseStock(Long productId, int quantity);

	    Product decreaseStock(Long productId, int quantity);

	    List<Product> getLowStockProducts();

}
