package com.example.grocery.integration;

import com.example.grocery.entity.GroceryItem;
import com.example.grocery.repository.GroceryItemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.web.server.LocalServerPort;
import org.springframework.http.*;

import java.util.Objects;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class GroceryItemIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private GroceryItemRepository repository;

    private String baseUrl;

    @BeforeEach
    void setUp() {
        baseUrl = "http://localhost:" + port + "/items";
        repository.deleteAll(); // Clean slate before each test
    }

    @Test
    void testCreateAndGetItem() {
        GroceryItem item = new GroceryItem(null, "Apple", 10, 2.5);

        // Create item
        ResponseEntity<GroceryItem> postResponse = restTemplate.postForEntity(baseUrl, item, GroceryItem.class);
        assertThat(postResponse.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        GroceryItem created = postResponse.getBody();
        assertThat(created).isNotNull();
        assertThat(created.getId()).isNotNull();

        // Get item by ID
        ResponseEntity<GroceryItem> getResponse = restTemplate.getForEntity(baseUrl + "/" + created.getId(), GroceryItem.class);
        assertThat(getResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        GroceryItem fetched = getResponse.getBody();
        assertThat(fetched).isNotNull();
        assertThat(fetched.getName()).isEqualTo("Apple");
        assertThat(fetched.getQuantity()).isEqualTo(10);
        assertThat(fetched.getPrice()).isEqualTo(2.5);
    }

    @Test
    void testUpdateItem() {
        GroceryItem item = new GroceryItem(null, "Banana", 5, 1.0);
        GroceryItem saved = repository.save(item);

        GroceryItem updated = new GroceryItem(saved.getId(), "Banana", 8, 1.2);
        HttpEntity<GroceryItem> request = new HttpEntity<>(updated);
        ResponseEntity<GroceryItem> response = restTemplate.exchange(baseUrl + "/" + saved.getId(), HttpMethod.PUT, request, GroceryItem.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        GroceryItem result = response.getBody();
        assertThat(result).isNotNull();
        assertThat(result.getQuantity()).isEqualTo(8);
        assertThat(result.getPrice()).isEqualTo(1.2);
    }

    @Test
    void testDeleteItem() {
        GroceryItem item = new GroceryItem(null, "Orange", 3, 1.5);
        GroceryItem saved = repository.save(item);

        restTemplate.delete(baseUrl + "/" + saved.getId());

        boolean exists = repository.findById(saved.getId()).isPresent();
        assertThat(exists).isFalse();
    }
}