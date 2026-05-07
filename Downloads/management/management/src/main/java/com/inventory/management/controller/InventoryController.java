package com.inventory.management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.inventory.management.entity.Product;
import com.inventory.management.service.InventoryService;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

   
    @PutMapping("/increase/{productId}")
    public Product increaseStock(@PathVariable Long productId,
                                 @RequestParam int quantity) {
        return inventoryService.increaseStock(productId, quantity);
    }

    
    @PutMapping("/decrease/{productId}")
    public Product decreaseStock(@PathVariable Long productId,
                                 @RequestParam int quantity) {
        return inventoryService.decreaseStock(productId, quantity);
    }

    // ⚠️ Low stock products
    @GetMapping("/low-stock")
    public List<Product> getLowStockProducts() {
        return inventoryService.getLowStockProducts();
    }
}
