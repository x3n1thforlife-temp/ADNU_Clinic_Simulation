import java.util.ArrayList;
import java.util.List;

public class InpatientBed {
    private int qtyBed;
    private List<Inpatient> inpatients;

    public InpatientBed(int qtyBed) {
      this.qtyBed = qtyBed;
      this.inpatients = new ArrayList<>();
    }
    
    public int qtyOccupied() {
        return inpatients.size();
    }

    public int qtyBed() {
        return qtyBed;
    }
    
    public int qtyOccupied(int input) {
      return qtyBed - inpatients.size();
    }

    public void addInpatient(Inpatient inpatient) {
      if (inpatients.size() < qtyBed) {
          inpatients.add(inpatient);
      } else {
          System.out.println("No availble beds.");
      }
    }
}
