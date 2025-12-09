package org.example.billsplitter.service;

import lombok.RequiredArgsConstructor;
import org.example.billsplitter.entity.Item;
import org.example.billsplitter.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemService {
    private final ItemRepository itemRepository;

    public Item addItem(String name, double price) {
        Item item = new Item();
        item.setName(name);
        item.setPrice(java.math.BigDecimal.valueOf(price));

        return itemRepository.save(item);
    }

    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }
}
