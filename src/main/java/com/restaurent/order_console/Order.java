package com.restaurent.order_console;

import java.util.ArrayList;

public class Order {
    private int tableNumber;
    private ArrayList<String> items = new ArrayList<>();

    public Order(int tableNumber) { this.tableNumber = tableNumber; }

    public int getTableNumber() { return tableNumber; }
    public ArrayList<String> getItems() { return items; }
    public void addItem(String itemId) { items.add(itemId); }
    public boolean removeItem(String itemId) { return items.remove(itemId); }
}
    

