package org.example.billsplitter;

import org.example.billsplitter.entity.Item;
import org.example.billsplitter.repository.ItemRepository;
import org.example.billsplitter.service.ItemService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)

public class ItemServiceTests {
    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private ItemService itemService;

    @Test
    void addItem_shouldSaveAndReturnItem() {

        String name = "Pizza";
        double price = 15.50;
        Item itemToSave = new Item();
        itemToSave.setName(name);
        itemToSave.setPrice(BigDecimal.valueOf(price));

        Item savedItem = new Item();
        savedItem.setId(1L);
        savedItem.setName(name);
        savedItem.setPrice(BigDecimal.valueOf(price));

        when(itemRepository.save(any(Item.class))).thenReturn(savedItem);


        Item result = itemService.addItem(name, price);


        assertEquals(1L, result.getId());
        assertEquals(name, result.getName());
        assertEquals(BigDecimal.valueOf(price), result.getPrice());
        verify(itemRepository, times(1)).save(any(Item.class));
    }

    @Test
    void getAllItems_shouldReturnAllItems() {
        // Arrange
        Item item1 = new Item();
        item1.setId(1L);
        item1.setName("Burger");
        item1.setPrice(BigDecimal.valueOf(10.0));
        Item item2 = new Item();
        item2.setId(2L);
        item2.setName("Fries");
        item2.setPrice(BigDecimal.valueOf(5.0));

        List<Item> expectedItems = List.of(item1, item2);


        when(itemRepository.findAll()).thenReturn(expectedItems);

        List<Item> result = itemService.getAllItems();


        assertEquals(2, result.size());
        assertEquals("Burger", result.get(0).getName());
        verify(itemRepository, times(1)).findAll();
    }
}
