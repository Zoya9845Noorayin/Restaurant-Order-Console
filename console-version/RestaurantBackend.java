import java.util.ArrayList;

public class RestaurantBackend
{
    private ArrayList<MenuItem> menu = new ArrayList<>();
    private ArrayList<Order> orders = new ArrayList<>();

    public RestaurantBackend()
    {
        menu.add(new MenuItem("F101", "Burger", 120));
        menu.add(new MenuItem("F102", "Pizza", 250));
        menu.add(new MenuItem("F103", "Pasta", 180));
        menu.add(new MenuItem("F104", "Sandwich", 100));
    }

    public void addMenuItem(String id, String name, double price)
    {
        for(MenuItem item : menu)
        {
            if(item.getItemId().equals(id))
            {
                System.out.println("Item ID already exists.");
                return;
            }
        }

        menu.add(new MenuItem(id, name, price));
        System.out.println("Menu item added successfully.");
    }

    public void displayMenu()
    {
        System.out.println("\n--- RESTAURANT MENU ---");

        for(MenuItem item : menu)
        {
            item.displayItem();
        }
    }

    public void placeOrder(int tableNumber, String itemId)
    {
        MenuItem selectedItem = null;

        for(MenuItem item : menu)
        {
            if(item.getItemId().equals(itemId))
            {
                selectedItem = item;
                break;
            }
        }

        if(selectedItem == null)
        {
            System.out.println("Invalid item ID.");
            return;
        }

        Order selectedOrder = null;

        for(Order order : orders)
        {
            if(order.getTableNumber() == tableNumber)
            {
                selectedOrder = order;
                break;
            }
        }

        if(selectedOrder == null)
        {
            selectedOrder = new Order(tableNumber);
            orders.add(selectedOrder);
        }

        selectedOrder.addItem(itemId);
        System.out.println("Order placed successfully.");
    }

    public void viewOrder(int tableNumber)
    {
        for(Order order : orders)
        {
            if(order.getTableNumber() == tableNumber)
            {
                System.out.println("\nTable: " + tableNumber);

                for(String id : order.getItems())
                {
                    for(MenuItem item : menu)
                    {
                        if(item.getItemId().equals(id))
                        {
                            item.displayItem();
                        }
                    }
                }

                return;
            }
        }

        System.out.println("No active order found.");
    }

    public void updateOrder(int tableNumber, String itemId, int choice)
    {
        for(Order order : orders)
        {
            if(order.getTableNumber() == tableNumber)
            {
                if(choice == 1)
                {
                    boolean found = false;

                    for(MenuItem item : menu)
                    {
                        if(item.getItemId().equals(itemId))
                        {
                            found = true;
                            break;
                        }
                    }

                    if(!found)
                    {
                        System.out.println("Invalid item ID.");
                        return;
                    }

                    order.addItem(itemId);
                    System.out.println("Item added.");
                }
                else if(choice == 2)
                {
                    if(order.getItems().remove(itemId))
                        System.out.println("Item removed.");
                    else
                        System.out.println("Item not found in order.");
                }

                return;
            }
        }

        System.out.println("Table order not found.");
    }

    public double calculateBill(int tableNumber)
    {
        double total = 0;

        for(Order order : orders)
        {
            if(order.getTableNumber() == tableNumber)
            {
                for(String id : order.getItems())
                {
                    for(MenuItem item : menu)
                    {
                        if(item.getItemId().equals(id))
                        {
                            total += item.getPrice();
                        }
                    }
                }

                return total;
            }
        }

        return -1;
    }

    public void closeOrder(int tableNumber)
    {
        for(Order order : orders)
        {
            if(order.getTableNumber() == tableNumber)
            {
                System.out.println("Final Bill: Rs." + calculateBill(tableNumber));
                orders.remove(order);
                System.out.println("Order closed successfully.");
                return;
            }
        }

        System.out.println("No active order found.");
    }

    public void generateSummary()
    {
        int totalItems = 0;
        double totalAmount = 0;

        for(Order order : orders)
        {
            totalItems += order.getItems().size();
            totalAmount += calculateBill(order.getTableNumber());
        }

        System.out.println("\n--- RESTAURANT SUMMARY ---");
        System.out.println("Active Tables: " + orders.size());
        System.out.println("Total Items Ordered: " + totalItems);
        System.out.println("Total Active Billing: Rs." + totalAmount);
    }
}

