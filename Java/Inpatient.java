import java.util.ArrayList;
import java.util.List;

public class Inpatient extends Person {
    private String status;
    
    public Inpatient(String name, String purpose, String status) {
      super(name, purpose);
      this.status = status;
    }

    public void setStatus(String status) {
      this.status = status;
    }
    
    public String getStatus() {
        return status;
    }
}
