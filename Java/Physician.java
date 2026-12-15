public class Physician extends Person {
    private boolean available;

    public Physician(String name, boolean available) {
      super(name, "");
      this.available = available;
    }

    public boolean isAvailable()
    {
      return available;
    }

}
