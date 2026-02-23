package questions;

import java.util.Scanner;

public class eligibility {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter the age of the voter ");
    int age = scanner.nextInt();
    scanner.nextLine();
    if(age >= 18){
      System.out.println(age + " Eligible to vote ");
    }
    else{
      System.out.println("Not eligible to vote ");

    }






    scanner.close();
  }

}
