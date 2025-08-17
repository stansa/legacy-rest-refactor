// src/main/java/com/example/legacyrest/CartController.java
package com.example.legacyrest;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/cart")
public class CartController {
    private Map<String, Integer> cart = new HashMap<>(); // In-memory cart

    @PostMapping("/add")
    public Boolean addItem(@RequestBody AddItemRequest request) {
        cart.put(request.getProductId(), cart.getOrDefault(request.getProductId(), 0) + request.getQuantity());
        return true;
    }

    @GetMapping
    public Map<String, Integer> getCart() {
        return cart;
    }

    @DeleteMapping("/remove")
    public Boolean removeItem(@RequestBody RemoveItemRequest request) {
        cart.remove(request.getProductId());
        return true;
    }

    @PutMapping("/update")
    public Boolean updateQuantity(@RequestBody UpdateQuantityRequest request) {
        if (cart.containsKey(request.getProductId())) {
            cart.put(request.getProductId(), request.getQuantity());
            return true;
        }
        return false;
    }

    @DeleteMapping("/clear")
    public Boolean clearCart() {
        cart.clear();
        return true;
    }
}