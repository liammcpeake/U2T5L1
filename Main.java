  import java.util.Scanner;

  public class Main {
    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      System.out.print("Enter an integer greater than 5: ");
      int userNumber = scanner.nextInt();
      while (userNumber <= 5) {
        System.out.print("Invalid input. Please enter an integer greater than 5: ");
        userNumber = scanner.nextInt();
      }
      if (userNumber > 5) {
        System.out.println("You entered: " + userNumber);
      } else {
        System.out.println("The number must be greater than 5.");
      }


    }
  }
