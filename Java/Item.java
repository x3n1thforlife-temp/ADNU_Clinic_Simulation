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
}

public class Paracetamol extends Item {
  Paracetamol(double price, int qty) {
    super(price, qty);
  }
}

public class BandAid extends Item {
  BandAid(double price, int qty) {
    super(price, qty);
  }
}

public class FaceMask extends Item {
  FaceMask(double price, int qty) {
    super(price, qty);
  }
}

public class SmallAlcoholSpray extends Item {
  SmallAlcoholSpray(double price, int qty) {
    super(price, qty);
  }
}
