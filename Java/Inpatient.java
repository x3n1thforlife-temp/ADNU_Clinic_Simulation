import java.util.ArrayList;
import java.util.List;

public class Inpatient extends Person {
    private String status;
    private List<InpatientBed> beds;
    
    public Inpatient(String name, String purpose, String status) {
      super(name, purpose);
      this.status = status;
      this.beds = new ArrayList<>();
    }

    public void addBed(InpatientBed bed) {
        this.beds.add(bed);
    }

    public void setStatus(String status) {
      this.status = status;
    }
    
    public String getStatus() {
        return status;
    }
}
