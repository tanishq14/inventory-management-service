package com.supply_chain_management.inventory_management_service.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.supply_chain_management.inventory_management_service.entity.Item;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {}
