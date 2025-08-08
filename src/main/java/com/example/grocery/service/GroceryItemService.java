package com.example.grocery.service;

import com.example.grocery.entity.GroceryItem;
import java.util.List;

public interface GroceryItemService {
    GroceryItem getItemById(Long id);
    List<GroceryItem> getAllItems();
    GroceryItem saveItem(GroceryItem item);
    GroceryItem updateItem(Long id, GroceryItem item);
    void deleteItem(Long id);
}