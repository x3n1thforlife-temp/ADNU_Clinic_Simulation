public class Person {
    protected String name;
    private String purpose;

    public Person(String name, String purpose){
      this.name = name;
      this.purpose = purpose;
    }

    public String name(){
      return name;
    }

    public String purpose(){
      return purpose;
    }
}
