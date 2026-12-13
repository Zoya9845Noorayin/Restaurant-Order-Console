import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        RestaurantBackend backend = new RestaurantBackend();

        int choice;

        do
        {
            System.out.println("\n===== RESTAURANT ORDER MANAGEMENT =====");
            System.out.println("1. Add Menu Item");
            System.out.println("2. Display Menu");
            System.out.println("3. Place Order");
            System.out.println("4. Update Order");
            System.out.println("5. View Table Order");
            System.out.println("6. Calculate Bill");
            System.out.println("7. Close Order");
            System.out.println("8. Generate Summary");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    System.out.print("Enter Item ID: ");
                    String id = sc.next();

                    System.out.print("Enter Item Name: ");
                    String name = sc.next();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    backend.addMenuItem(id, name, price);
                    break;

                case 2:
                    backend.displayMenu();
                    break;

                case 3:
                    System.out.print("Enter Table Number: ");
                    int table = sc.nextInt();

                    System.out.print("Enter Item ID: ");
                    id = sc.next();

                    backend.placeOrder(table, id);
                    break;

                case 4:
                    System.out.print("Enter Table Number: ");
                    table = sc.nextInt();

                    System.out.print("Enter Item ID: ");
                    id = sc.next();

                    System.out.println("1. Add Item");
                    System.out.println("2. Remove Item");
                    System.out.print("Enter choice: ");
                    int updateChoice = sc.nextInt();

                    backend.updateOrder(table, id, updateChoice);
                    break;

                case 5:
                    System.out.print("Enter Table Number: ");
                    table = sc.nextInt();

                    backend.viewOrder(table);
                    break;

                case 6:
                    System.out.print("Enter Table Number: ");
                    table = sc.nextInt();

                    double bill = backend.calculateBill(table);

                    if(bill == -1)
                        System.out.println("No active order found.");
                    else
                        System.out.println("Total Bill: Rs." + bill);

                    break;

                case 7:
                    System.out.print("Enter Table Number: ");
                    table = sc.nextInt();

                    backend.closeOrder(table);
                    break;

                case 8:
                    backend.generateSummary();
                    break;

                case 9:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while(choice != 9);

        sc.close();
    }
}
