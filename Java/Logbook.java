public class Logbook{
    private String name;
    private String purpose;
    private String date;

    public Log(String name, purpose, date){
      this.name = name;
      this.purpose = purpose;
      this.date = date;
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
}


import java.util.ArrayList;
import java.util.List;

public class Logbook{
    private String date;
    private List<Person> persons;

    public Logbook(String date){
      this.date = date;
      this.persons = new ArrayList<>();
    }

    public void registerDate(String input){
      this.date = input;
    }

    public void addPerson(Person person) {
      this.persons.add(person);
    }
    
    public void displayPersons(){
        for (Person person : persons) {
            System.out.println("Name: " + person.getName());
            System.out.println("Purpose: " + person.getPurpose());
        }
    }
}
