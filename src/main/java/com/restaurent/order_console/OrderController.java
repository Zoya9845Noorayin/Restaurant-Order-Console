package com.restaurent.order_console;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class OrderController {
    private final RestaurantBackend backend;

    public OrderController(RestaurantBackend backend) { this.backend = backend; }

    @GetMapping("/menu")
    public Object menu() { return backend.getMenu(); }

    @PostMapping("/command")
    public Object command(@RequestBody Map<String, String> req) {
        try {
            String action = req.get("action");
            int table = Integer.parseInt(req.getOrDefault("table", "0"));
            String id = req.get("id");

            switch (action) {
                case "ADD_MENU":
                    return Map.of("message", backend.addMenuItem(
                            id, req.get("name"), Double.parseDouble(req.get("price"))));
                case "PLACE":
                    return Map.of("message", backend.placeOrder(table, id));
                case "UPDATE":
                    return Map.of("message", backend.updateOrder(
                            table, id, Integer.parseInt(req.get("choice"))));
                case "VIEW":
                case "BILL": {
                    Object order = backend.viewOrder(table);
                    return order != null ? order : Map.of("error", "No active order found.");
                }
                case "CLOSE": {
                    Object bill = backend.closeOrder(table);
                    return bill != null ? bill : Map.of("error", "No active order found.");
                }
                case "SUMMARY":
                    return backend.generateSummary();
                default:
                    return Map.of("error", "Unknown action");
            }
        } catch (Exception e) {
            return Map.of("error", "Invalid input: " + e.getMessage());
        }
    }
}