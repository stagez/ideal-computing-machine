package questions;

import java.util.Scanner;

public class leapYearChecker {

  public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter the year: ");

    int num = scanner.nextInt();

    scanner.nextLine();

    if((num % 4 == 0 )&& (num % 400 != 0 || num % 100 == 0)){

      System.out.println("The year is a leap year");
    }
    else{
      System.out.println("The year is not a leap year");
    }


    scanner.close();


  }

}
