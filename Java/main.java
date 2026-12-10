import java.util.Scanner;

public class Main {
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
  
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    boolean stop = false;
    do {
      clearScreen();
      line();
      emptySegment();
      tab();
      System.out.print("Ateneo Clinic Operations System");
      fill(6);
      emptySegment();
      tab();
      System.out.print("Options:");
      fill(29);
      emptySegment();
      tab();
      System.out.print("[1] Administrator Login");
      fill(14);
      tab();
      System.out.print("[2] User Login");
      fill(23);
      tab();
      System.out.print("[3] Exit");
      fill(29);
      emptySegment();
      line();
      System.out.println();
      System.out.print("Enter your choice: ");
      int choice = scanner.nextInt();
      switch (choice) {
        case 1:
          clearScreen();
          line();
          emptySegment();
          line();
          System.out.println("Work in Progress");
          scanner.nextLine();
          scanner.nextLine();
          break;
        case 2:
          clearScreen();
          line();
          emptySegment();
          line();
          System.out.println("Work in Progress");
          scanner.nextLine();
          scanner.nextLine();
          break;
        case 3:
          stop = true;
          break;
        default:
          clearScreen();
          line();
          emptySegment();
          line();
          System.out.println("ERROR: Wrong Input. Please try again.");
          scanner.nextLine();
          scanner.nextLine();
          break;
      }
    } while (!stop);
    scanner.close();
  }
}
