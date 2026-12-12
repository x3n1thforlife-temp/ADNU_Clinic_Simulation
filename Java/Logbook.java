import java.util.ArrayList;
import java.util.List;

public class Logbook{
    private String name;
    private String purpose;
    private String date;
    private List<Person> persons;

    public Logbook(String name, String purpose, String date){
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
      this.date = input;
    }

    public void addPerson(Person person) {
      this.persons.add(person);
    }
    
    public void displayPersons(){
        System.out.println("\n--- REGISTERED VISITORS ---");

        for (Person person : persons) {
            System.out.println("Name: " + person.name());
            System.out.println("Purpose: " + person.purpose());
            System.out.println("Date: " + date);
            System.out.println("---------------------------");
        }
    }
}
