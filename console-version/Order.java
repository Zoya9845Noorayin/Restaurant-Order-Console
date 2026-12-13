
import java.util.ArrayList;

public class Order
{
    private int tableNumber;
    private ArrayList<String> items;

    public Order(int tableNumber)
    {
        this.tableNumber = tableNumber;
        items = new ArrayList<>();
    }

    public int getTableNumber()
    {
        return tableNumber;
    }

    public ArrayList<String> getItems()
    {
        return items;
    }

    public void addItem(String itemId)
    {
        items.add(itemId);
    }

    public void removeItem(String itemId)
    {
        items.remove(itemId);
    }
}