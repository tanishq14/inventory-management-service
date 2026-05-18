package com.supply_chain_management.inventory_management_service.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.supply_chain_management.inventory_management_service.entity.Item;
import com.supply_chain_management.inventory_management_service.dto.ItemRequest;
import com.supply_chain_management.inventory_management_service.dto.ItemResponse;
import com.supply_chain_management.inventory_management_service.repository.ItemRepository;

@Service
@RequiredArgsConstructor
public class InventoryService {
    private final ItemRepository itemRepository;

    public ItemResponse addItem(ItemRequest request) {
        Item item = new Item();
        item.setItemName(request.getItemName());
        item.setQuantity(request.getQuantity());
        item.setCost(request.getCost());
        Item savedItem = itemRepository.save(item);
        return mapToResponse(savedItem);
    }

    public ItemResponse updateItem(Long id, ItemRequest request) {
        Optional<Item> optionalItem = itemRepository.findById(id);
        if (optionalItem.isPresent()) {
            Item item = optionalItem.get();
            item.setItemName(request.getItemName());
            item.setQuantity(request.getQuantity());
            item.setCost(request.getCost());
            Item updatedItem = itemRepository.save(item);
            return mapToResponse(updatedItem);
        }
        throw new RuntimeException("Item not found");
    }

    public boolean deleteItem(Long id) {
        if (!itemRepository.existsById(id)) {
            return false;
        }
        itemRepository.deleteById(id);
        return true;
    }

    public boolean checkAvailability(Long id, int requiredQuantity) {
        Optional<Item> optionalItem = itemRepository.findById(id);
        return optionalItem.isPresent() && optionalItem.get().getQuantity() >= requiredQuantity;
    }

    public ItemResponse getItemById(Long id) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));
        return mapToResponse(item);
    }

    public List<ItemResponse> getAllItems() {
        List<Item> items = itemRepository.findAll();
        return items.stream()
                .map(item -> {
                    ItemResponse response = new ItemResponse();
                    response.setId(item.getId());
                    response.setItemName(item.getItemName());
                    response.setQuantity(item.getQuantity());
                    response.setCost(item.getCost());
                    return response;
                })
                .collect(Collectors.toList());
    }

    private ItemResponse mapToResponse(Item item) {
        ItemResponse response = new ItemResponse();
        response.setId(item.getId());
        response.setItemName(item.getItemName());
        response.setQuantity(item.getQuantity());
        response.setCost(item.getCost());
        return response;
    }
}
