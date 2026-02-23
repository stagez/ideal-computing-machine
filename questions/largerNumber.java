import java.util.Scanner;

public class largerNumber {
  public static void main(String[] args){

    Scanner scanner = new Scanner(System.in);

    System.out.println("Enter the first number");

    int num1 = scanner.nextInt();

    System.out.println("Enter the second number");

    int num2 = scanner.nextInt();

    scanner.nextLine();

    if(num1 > num2){

      System.out.println("The largest number is: " + num1);
    }
    else if(num2 > num1){

      System.out.println("The largest number is: " + num2);
    }


    scanner.close();
  }
}
