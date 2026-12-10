import java.util.ArrayList;
import java.util.List;

public class Inpatient extends Person {
    private List<InpatientBed> beds;
    
    Inpatient(String name, String purpose, void status) {
      super(name, purpose, status);
      this.beds = new ArrayList<>();
    }

    public void addBed(InpatientBed bed) {
      this.beds.add(bed);
    }
}

public class InpatientBed {
    private int qtyBed;
    private List<Inpatient> inpatients;

    InpatientBed() {
      this.inpatients = new ArrayList<>();
    }
    
    public int qtyOccupied(int input) {
      return qtyBed - input;
    }

    public void addInpatient(Inpatient inpatient) {
      this.inpatients.add(inpatient);
    }
}
