package com.techie.microservices.inventory.controller;

import com.techie.microservices.inventory.dto.InventoryResponse;
import com.techie.microservices.inventory.model.Inventory;
import com.techie.microservices.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<InventoryResponse> isInStock(@RequestParam List<String> skuCodes) {
        List<InventoryResponse> d = inventoryService.isInStock(skuCodes);
        return d;
    }

    @GetMapping("/getAll")
    @ResponseStatus(HttpStatus.OK)
    public List<Inventory> getInventories() {
        return  inventoryService.getAllInventories();
    }
}
