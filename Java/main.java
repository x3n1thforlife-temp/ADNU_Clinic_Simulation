import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    boolean stop = false;

    do {
      System.out.println();
      printTitle("Ateneo Clinic Operations System");
      System.out.println("Options:");
      System.out.println("[1] Administrator Login");
      System.out.println("[2] User Login");
      System.out.println("[3] Exit");
      System.out.print("Enter your choice: ");
      int choice = scanner.nextInt();
      switch (choice) {
        case 1:
          break;
        case 2:
          Logbook();
          stop = true;
          break;
        case 3:
          stop = true;
          break;
        default:
          System.out.println("ERROR: Wrong Input. Please try again.");
          break;
      }
    } while (!stop);
    scanner.close();
  }

  private static void Logbook() {
    Logbook logbook = new Logbook("", "", "");

    Scanner logscanner = new Scanner(System.in);

    System.out.println("\n--- LOGBOOK ---");
    System.out.print("Enter visitor name: ");
    String name = logscanner.nextLine();

    int choice;
    String purpose = "";

    do {
      System.out.println("Enter purpose of visit: ");
      System.out.println("Options:");
      System.out.println("[1] Purchase");
      System.out.println("[2] Checkup");
      System.out.println("[3] Inpatient");
      System.out.println("[4] Other");
      System.out.print("Enter your choice: ");

      choice = logscanner.nextInt();
      logscanner.nextLine();
      
      switch (choice) {
        case 1:
          purpose = "Purchase";
          break;
        case 2:
          purpose = "Checkup";
          break;
        case 3:
          purpose = "Inpatient";
          break;
        case 4:
          System.out.print("Indicate the purpose of visit: ");
          purpose = logscanner.nextLine();
          // Just stops the program i think
          // not part of the scope
          break;
        default:
          System.out.println("ERROR: Wrong Input. Please try again.");
          break;
      }
    } while (choice < 1 || choice > 4);

    Visitor visitor = new Visitor(name, purpose);

    System.out.println("\n\nVisitor successfully registered!");

    logbook.registerDate(LocalDate.now().toString());
    logbook.addPerson(visitor);
    
    logbook.displayPersons();

    switch (choice) {
      case 1:
          Purchase();
          break;
      case 2:
          Checkup(name);
          break;
      case 3:
          Inpatient(name);
          break;
      default:
          break;
    }
    logscanner.close();
  }

  private static void Purchase() {
    TransactionBook transactions = new TransactionBook(0, 0.0);

    Paracetamol paracetamol = new Paracetamol(2.00, 100);
    BandAid bandAid = new BandAid(5.00, 50);
    FaceMask faceMask = new FaceMask(10.00, 100);
    SmallAlcoholSpray alcohol = new SmallAlcoholSpray(35.00, 20);

    Scanner purscanner = new Scanner(System.in);

    Item selectedItem = null;
    int itemChoice;
    int quantity;
    String itemName = "";

    do {
      System.out.println("\n--- TRANSACTION BOOK ---");

      System.out.println("1. Paracetamol - P2.00");
      System.out.println("2. Band-Aid - P5.00");
      System.out.println("3. Face Mask - P10.00");
      System.out.println("4. Small Alcohol Spray - P35.00");

      System.out.print("Select an item: ");
      itemChoice = purscanner.nextInt();

      System.out.print("Enter quantity: ");
      quantity = purscanner.nextInt();
      purscanner.nextLine();

      switch (itemChoice) {
          case 1:
              selectedItem = paracetamol;
              itemName = "Paracetamol";
              break;
          case 2:
              selectedItem = bandAid;
              itemName = "Band-Aid";
              break;
          case 3:
              selectedItem = faceMask;
              itemName = "Face Mask";
              break;
          case 4:
              selectedItem = alcohol;
              itemName = "Small Alcohol Spray";
              break;
          default:
              System.out.println("Invalid item selection.");
      }

    } while (itemChoice < 1 || itemChoice > 4);
  
    if (transactions.purchase(selectedItem, quantity)) 
    {
        System.out.println("\nPurchase successful!");
        System.out.println("Item: " + itemName);
        System.out.println("Quantity: " + quantity);
        System.out.printf("Amount: P%.2f%n", selectedItem.getPrice() * quantity);
    } 
    else 
    {
        System.out.println("Invalid quantity or insufficient stock.");
    }

    System.out.println("\n--- TRANSACTION SUMMARY ---");
    System.out.println("Total Quantity: " + transactions.totalQty());
    System.out.printf("Total Amount: P%.2f%n", transactions.totalAmount());

    purscanner.close();
  }

  private static void Checkup(String patientName) {
    Physician physician = new Physician("Clinic Physician", true);
    Checkup checkup = new Checkup();

    Scanner checkscanner = new Scanner(System.in);

    System.out.println("\n--- CHECKUPS ---");
    System.out.println("Physician: " + physician.name());
    System.out.println("Current availability: " + (physician.isAvailable() ? "Available" : "Unavailable"));
    System.out.println("1. Request checkup");
    System.out.println("0. Return");
    int choice;

      System.out.print("Enter your choice: ");
      choice = checkscanner.nextInt();
      checkscanner.nextLine();

    switch (choice) {
        case 1:
            if (!physician.isAvailable()) {
              System.out.println("Checkup cannot proceed. No physician is available.");
            }
            else {
              System.out.print("Enter simulated consultation result: ");
              String result = checkscanner.nextLine();
              checkup.result(result);

              System.out.println("Checkup recorded for " + patientName + ".");
              System.out.println("Result: " + checkup.getResult());
            }
            break;
        default:
            System.out.println("Invalid selection.");
    }
    checkscanner.close();
  }

  private static void Inpatient(String patientName) {
    InpatientBed beds = new InpatientBed(3);

    Scanner patscanner = new Scanner(System.in);

    System.out.println("\n--- INPATIENT ---");

    System.out.print("Enter purpose: ");
    String patientPurpose = patscanner.nextLine();

    Inpatient patient = new Inpatient(patientName, patientPurpose,"Admitted");

    int previousOccupied = beds.qtyOccupied();

    beds.addInpatient(patient);

    if (beds.qtyOccupied() > previousOccupied) 
    {
        System.out.println("Patient successfully admitted!");
    }

    System.out.println("\n--- BED STATUS ---");
    System.out.println("Total Beds: " + beds.qtyBed());
    System.out.println("Occupied Beds: " + beds.qtyOccupied());
    System.out.println("Available Beds: " + (beds.qtyBed() - beds.qtyOccupied()));

    patscanner.close();
  }

  private static void printTitle(String title) {
    System.out.println("\n================================");
    System.out.println(title);
    System.out.println("================================");
  }


  public static void line() {
    System.out.println("-".repeat(40));
  }

  public static void emptySegment() {
    System.out.print("|");
    for (int i = 0; i < 38; i++) System.out.print(" ");
    System.out.println("|");
  }

  public static void tab() {
    System.out.print("| ");
  }

  public static void fill(int space) {
    for (int i = 0; i < space; i++) System.out.print(" ");
    System.out.println("|");
  }

  public static void clearScreen() {
    System.out.print("\033[H\033[2J");
    System.out.flush();
  }

}
