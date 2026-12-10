import java.util.ArrayList;
import java.util.List;

public class Logbook{
    private String name;
    private String purpose;
    private String date;

    private List<Person> persons;

    public Log(String name, purpose, date){
      this.name = name;
      this.purpose = purpose;
      this.date = date;
      this.persons = new ArrayList<>();
    }

    public void registerName(String input){
      this.name = input;
    }

    public void registerPurpose(String input){
      this.purpose = input;
    }

    public void registerDate(String input){
      this.purpose = input;
    }

    public void addPerson(Person person) {
      this.persons.add(person);
    }
}
