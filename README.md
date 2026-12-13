# 🍽️ Restaurant Order Routing Management Console

 https://restaurant-order-console-2.onrender.com

A web-based restaurant order management system built with **Java, Spring Boot, HTML, CSS and JavaScript**.

## Features

- Add and view menu items (unique item IDs)
- Place orders for a table
- Update orders (add or remove items)
- View a table's order
- Calculate the bill (subtotal, 5% tax, total)
- Close an order and print the final bill
- Generate a summary of all active tables

## Core Concepts Used

- **HashMap<String, MenuItem>**: stores the menu, with the item ID as the unique key
- **HashMap<Integer, Order>**: stores active table orders, with the table number as the key
- **switch-case**: `OrderController` routes each action (PLACE, UPDATE, BILL, CLOSE, SUMMARY and so on) to the right logic

## Technologies

- Java 17
- Spring Boot (Spring Web)
- Maven
- HTML, CSS, JavaScript (Fetch API)

## Project Structure

```
src/main/java/com/restaurent/order_console/
    MenuItem.java
    Order.java
    RestaurantBackend.java
    OrderController.java
    OrderConsoleApplication.java
src/main/resources/static/
    index.html
```

## How to Run

1. Install JDK 17 or higher.
2. Clone the repository:
   ```
   git clone https://github.com/Zoya9845Noorayin/Restaurant-Order-Console.git
   ```
3. Open the project folder and run:
   ```
   mvnw spring-boot:run
   ```
4. Open **http://localhost:8080** in your browser.

## How It Works

```
Browser (index.html + fetch)
   -> OrderController (switch-case routing)
   -> RestaurantBackend (HashMap logic)
   -> JSON response shown on the page
```

## Note

Data is stored in memory, so it resets when the application restarts.

## Author

Zoya9845Noorayin
