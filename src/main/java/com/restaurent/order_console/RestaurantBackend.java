package com.restaurent.order_console;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class RestaurantBackend {
    private HashMap<String, MenuItem> menu = new LinkedHashMap<>();   // itemId -> MenuItem
    private HashMap<Integer, Order> orders = new HashMap<>();         // table -> Order

    public RestaurantBackend() {
        menu.put("F101", new MenuItem("F101", "Burger", 120));
        menu.put("F102", new MenuItem("F102", "Pizza", 250));
        menu.put("F103", new MenuItem("F103", "Pasta", 180));
        menu.put("F104", new MenuItem("F104", "Sandwich", 100));
    }

    public String addMenuItem(String id, String name, double price) {
        if (menu.containsKey(id)) return "Item ID already exists.";
        menu.put(id, new MenuItem(id, name, price));
        return "Menu item added successfully.";
    }

    public Collection<MenuItem> getMenu() { return menu.values(); }

    public String placeOrder(int table, String itemId) {
        if (!menu.containsKey(itemId)) return "Invalid item ID.";
        orders.computeIfAbsent(table, t -> new Order(t)).addItem(itemId);
        return "Order placed successfully.";
    }

    public String updateOrder(int table, String itemId, int choice) {
        Order order = orders.get(table);
        if (order == null) return "Table order not found.";
        if (choice == 1) {
            if (!menu.containsKey(itemId)) return "Invalid item ID.";
            order.addItem(itemId);
            return "Item added.";
        } else if (choice == 2) {
            return order.removeItem(itemId) ? "Item removed." : "Item not found in order.";
        }
        return "Invalid update choice.";
    }

    public Map<String, Object> viewOrder(int table) {
        Order order = orders.get(table);
        if (order == null) return null;

        Map<String, Integer> counts = new LinkedHashMap<>();
        for (String id : order.getItems()) counts.merge(id, 1, Integer::sum);

        List<Map<String, Object>> lines = new ArrayList<>();
        double subtotal = 0;
        for (Map.Entry<String, Integer> e : counts.entrySet()) {
            MenuItem m = menu.get(e.getKey());
            double amount = m.getPrice() * e.getValue();
            subtotal += amount;
            Map<String, Object> line = new LinkedHashMap<>();
            line.put("id", m.getItemId());
            line.put("name", m.getItemName());
            line.put("price", m.getPrice());
            line.put("qty", e.getValue());
            line.put("amount", amount);
            lines.add(line);
        }
        double tax = subtotal * 0.05;
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("table", table);
        result.put("lines", lines);
        result.put("subtotal", subtotal);
        result.put("tax", tax);
        result.put("total", subtotal + tax);
        return result;
    }

    public Map<String, Object> closeOrder(int table) {
        Map<String, Object> bill = viewOrder(table);
        if (bill != null) orders.remove(table);
        return bill;
    }

    public Map<String, Object> generateSummary() {
        int totalItems = 0;
        double totalAmount = 0;
        for (Order o : orders.values()) {
            totalItems += o.getItems().size();
            totalAmount += (double) viewOrder(o.getTableNumber()).get("total");
        }
        Map<String, Object> s = new LinkedHashMap<>();
        s.put("activeTables", orders.size());
        s.put("totalItems", totalItems);
        s.put("totalBilling", totalAmount);
        return s;
    }
}
