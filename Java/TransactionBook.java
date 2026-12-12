import java.util.ArrayList;
import java.util.List;

public class TransactionBook {
  private int totalQty;
  private double totalAmount;

  private List<Item> items;
  private List<Visitor> visitors;

  public TransactionBook(int totalQty, double totalAmount) {
    this.totalQty = totalQty;
    this.totalAmount = totalAmount;
    this.items = new ArrayList<>();
    this.visitors = new ArrayList<>();
  }

  public void registerQuantity(int input) {
    this.totalQty = input;
  }

  public void registerAmount(double input) {
    this.totalAmount = input;
  }

  public void addItem(Item item) {
    this.items.add(item);
  }
  
  public void addVisitor(Visitor visitor) {
    this.visitors.add(visitor);
  }


  public double calculateTotal() {
      double total = 0;
      
      for(Item item : items) {
          total += item.getPrice() * item.getQty();
      }
      
      return total;
  }

  public boolean purchase(Item item, int quantity) 
  {
    if (quantity <= 0 || quantity > item.getQty()) 
    {
        return false;
    }

    item.reduceQty(quantity);
    items.add(item);

    totalQty += quantity;
    totalAmount += item.getPrice() * quantity;

    return true;
  }

  public int totalQty()
  {
    return totalQty;
  }
  
  public double totalAmount()
  {
    return totalAmount;
  }
}
