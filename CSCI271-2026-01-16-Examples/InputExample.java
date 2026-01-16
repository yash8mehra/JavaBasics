import java.util.Scanner;

public class InputExample {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    int x = input.nextInt();
    String sentence = input.nextLine();
    
    input.close(); // Make sure to always
      // close your input objects
  }
}
