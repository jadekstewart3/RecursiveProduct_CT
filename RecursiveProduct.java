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


    scnr.close();

    public static double getNumber(Scanner scnr, int position) {
      while(true){
        System.out.print("Enter number " + position + " of " + COUNT + ": ");
        String input = scnr.nextline().trim();
        try{
          return Double.parseDouble(input);
        } catch (NumberFormatexception e){
          System.out.println("Error: Please enter a numeric value");
        }
      }
    }
  }
}