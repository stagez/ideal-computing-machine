package questions;

import java.util.Scanner;

class positiveNegative {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter the number ");
    int num = scanner.nextInt();
    scanner.nextLine();
    if(num > 0 || num < 0){
      System.out.print( num + " Is a positive number ");
    }
    else{
      System.out.print(num + " Is a negative number");

    }







    scanner.close();
  }

}