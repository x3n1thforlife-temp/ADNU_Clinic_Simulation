public class TransactionBook {
  private int totalQty;
  private double totalAmount;

  public Transaction(int totalQty, double totalAmount) {
    this.totalQty = totalQty;
    this.totalAmount = totalAmount;
  }

  public void registerQuantity(int input) {
    this.totalQty = input;
  }
}
