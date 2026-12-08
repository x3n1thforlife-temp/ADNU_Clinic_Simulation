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
      System.out.println("Enter name: ");
      this.name = input;
    }

    public void registerPurpose(String input){
      System.out.println("Enter purpose: ");
      this.purpose = input;
    }

    public void registerDate(String input){
      System.out.println("Enter date: ");
      this.purpose = input;
    }
}
