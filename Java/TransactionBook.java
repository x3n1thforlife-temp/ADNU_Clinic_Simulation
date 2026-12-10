import java.util.ArrayList;
import java.util.List;

public class TransactionBook {
  private int totalQty;
  private double totalAmount;

  private List<Item> items;
  private List<Visitor> visitors;

  public Transaction(int totalQty, double totalAmount) {
    this.totalQty = totalQty;
    this.totalAmount = totalAmount;
    this.items = new ArrayList<>();
    this.visitors = new ArrayList<>();
  }

  public void registerQuantity(int input) {
    this.totalQty = input;
  }

  public void registerAmount(int input) {
    this.totalAmount = input;
  }

  public void addPerson(Visitor visitor) {
    this.visitors.add(visitor);
  }

}
