public class Item {
  private double price;
  private int qty;

  public Item(double price, int qty) {
    this.price = price;
    this.qty = qty;
  }

  public void setPrice(double price) {
    this.price = price;
  }

  public void setQty(int qty) {
    this.qty = qty;
  }
  
  public double getPrice() {
    return price;
  }
  
  public int getQty() {
    return qty;  
  }

  public void reduceQty(int amount)
  {
    qty -= amount;
  }
}
