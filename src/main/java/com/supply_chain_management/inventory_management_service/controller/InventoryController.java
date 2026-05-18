package com.supply_chain_management.inventory_management_service.controller;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.supply_chain_management.inventory_management_service.dto.ItemRequest;
import com.supply_chain_management.inventory_management_service.dto.ItemResponse;
import com.supply_chain_management.inventory_management_service.service.InventoryService;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {
    private final InventoryService inventoryService;

    @PostMapping("/add")
    public ResponseEntity<?> addItem(@RequestBody ItemRequest request) {
        try {
            ItemResponse newItem = inventoryService.addItem(request);
            return new ResponseEntity<>(newItem, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Item addition failed", HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateItem(@PathVariable Long id, @RequestBody ItemRequest request) {
        try {
            ItemResponse updatedItem = inventoryService.updateItem(id, request);
            return new ResponseEntity<>(updatedItem, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>("Item not found", HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>("Item update failed", HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteItem(@PathVariable Long id) {
        try {
            boolean deleted = inventoryService.deleteItem(id);
            if (deleted) {
                return new ResponseEntity<>("Item deleted successfully", HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Item not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>("Item deletion failed", HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping({"/item", "/item/{id}"})
    public ResponseEntity<?> getItem(@PathVariable(required = false) Long id) {
        try {
            if (id == null) {
                List<ItemResponse> allItems = inventoryService.getAllItems();
                return new ResponseEntity<>(allItems, HttpStatus.OK);
            } else {
                ItemResponse itemResponse = inventoryService.getItemById(id);
                return new ResponseEntity<>(itemResponse, HttpStatus.OK);
            }
        } catch (RuntimeException e) {
            return new ResponseEntity<>("Item not found", HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>("Error fetching item details", HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/check-availability/{id}/{requiredQuantity}")
    public ResponseEntity<?> checkAvailability(@PathVariable Long id, @PathVariable int requiredQuantity) {
        try {
            boolean available = inventoryService.checkAvailability(id, requiredQuantity);
            if (available) {
                return new ResponseEntity<>("Item is available with sufficient quantity", HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Item is not available or insufficient quantity", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>("Error checking item availability", HttpStatus.BAD_REQUEST);
        }
    }
}