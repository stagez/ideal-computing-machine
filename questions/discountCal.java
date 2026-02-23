package questions;

import java.util.Scanner;

public class discountCal {
  public static void main(String[] args){

    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter the purchase amount: ");

    int num = scanner.nextInt();

    if(num > 1000){

      System.out.println("The final purchase is " + (num - (num * 0.1)));
    }
    else if(num < 1000){

  System.out.println("The final purchase is " + (num - (num * 0.05)));
    }


    scanner.close();
  }

}
