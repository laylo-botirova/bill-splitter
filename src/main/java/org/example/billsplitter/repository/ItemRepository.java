package org.example.billsplitter.repository;

import org.example.billsplitter.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ItemRepository extends JpaRepository<Item, Long > {
    Optional<Item> findByName(String name);
}
