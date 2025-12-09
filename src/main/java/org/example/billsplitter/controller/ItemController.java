package org.example.billsplitter.controller;

import lombok.RequiredArgsConstructor;
import org.example.billsplitter.dto.ItemDto;
import org.example.billsplitter.entity.Item;
import org.example.billsplitter.service.ItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @PostMapping
    public Item addItem(@RequestBody ItemDto request) {
        return itemService.addItem(request.getName(), request.getPrice().doubleValue());
    }

    @GetMapping
    public List<Item> getAllItems() {
        return itemService.getAllItems();
    }


}
