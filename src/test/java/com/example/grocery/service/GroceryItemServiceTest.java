package com.example.grocery.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.grocery.entity.GroceryItem;
import com.example.grocery.repository.GroceryItemRepository;

@ExtendWith(MockitoExtension.class)
public class GroceryItemServiceTest {

    @Mock
    private GroceryItemRepository repository;

    @InjectMocks
    private GroceryItemService service;

    @Test
    void testAddItem() {
        GroceryItem item = new GroceryItem(null, "Apple", 10, 2.5);
        when(repository.save(item)).thenReturn(item);

        GroceryItem result = service.saveItem(item);

        assertEquals("Apple", result.getName());
        verify(repository).save(item);
    }
}