public class Inpatient extends Person {
    Inpatient(String name, String purpose, void status) {
      super(name, purpose, status);
    }
}

public class InpatientBed {
    private int qtyBed;
    
    public int qtyOccupied(int input) {
      return qtyBed - input;
    }
}
