import java.util.Scanner;
/**
 * RecursiveProduct asks the user for five numbers and uses a
 * recursive method to calculate the product of all five.
 */
public class RecursiveProduct {
  //how many numbers the user can enter
  static final int COUNT = 5;

  public static void main(String[] args){
    Scanner scnr = new Scanner(System.in);
    double[] numbers = new double[COUNT];

     // start the recursion at the first number (index 0)
    double product = calculateProduct(numbers, 0);
    System.out.printf("The product of your five numbers is: %,.2f%n", product);

    scnr.close();  
  }

  public static double getNumber(Scanner scnr, int position) {
    while(true){
      System.out.print("Enter number " + position + " of " + COUNT + ": ");
      String input = scnr.nextLine().trim();
      try{
        return Double.parseDouble(input);
      } catch (NumberFormatException e){
        System.out.println("Error: Please enter a numeric value");
      }
    }
  }

  public static double calculateProduct(double[] numbers, int index) {
    if (index == numbers.length) {
      return 1; 
    }
    return numbers[index] * calculateProduct(numbers, index + 1);
  }
}