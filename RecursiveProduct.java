import java.util.Scanner;
/**
 * RecursiveProduct asks the user for five numbers and uses a
 * recursive method to calculate the product of all five.
 */
public class RecursiveProduct {
  //how many numbers the user can enter
  static final int COUNT = 5;

  /**
   * Entry point: sets up input, calculates the product, and prints the result.
   */
  public static void main(String[] args){
    // Scanner reads the user's input from the keyboard
    Scanner scnr = new Scanner(System.in);
    // array that holds the numbers the user enters
    double[] numbers = new double[COUNT];

    // ask the user for each number and store it in the array
    for (int i = 0; i < COUNT; i++) {
      numbers[i] = getNumber(scnr, i + 1);
    }

     // start the recursion at the first number (index 0)
    double product = calculateProduct(numbers, 0);
    // print the result with comma separators and two decimal places
    System.out.printf("The product of your five numbers is: %,.2f%n", product);

    // close the scanner now that we are done reading input
    scnr.close();
  }

  /**
   * Prompts the user for a single number and keeps asking until
   * a valid numeric value is entered.
   *
   * @param scnr     the Scanner used to read input
   * @param position which number is being asked for (1 through COUNT)
   * @return the number the user entered
   */
  public static double getNumber(Scanner scnr, int position) {
    // loop until the user gives valid input
    while(true){
      System.out.print("Enter number " + position + " of " + COUNT + ": ");
      // read the whole line and remove extra spaces
      String input = scnr.nextLine().trim();
      try{
        // try to turn the text into a number; return it if it works
        return Double.parseDouble(input);
      } catch (NumberFormatException e){
        // the input wasn't a number, so tell the user and ask again
        System.out.println("Error: Please enter a numeric value");
      }
    }
  }

  /**
   * Recursively multiplies every number in the array, starting at index.
   *
   * @param numbers the numbers to multiply
   * @param index   the position to start multiplying from
   * @return the product of numbers[index] through the end of the array
   */
  public static double calculateProduct(double[] numbers, int index) {
    // base case: past the last element, return 1
    // (1 is the multiplicative identity, so it doesn't change the product)
    if (index == numbers.length) {
      return 1;
    }
    // recursive case: multiply the current number by the product of the rest
    return numbers[index] * calculateProduct(numbers, index + 1);
  }
}
