package questions;

import java.util.Scanner;

public class weekendChecker {
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    System.out.println(" Enter a number from 1 - 7");
    int num = scanner.nextInt();
    scanner.nextLine();
    if((num >= 1) && (num <= 5))
    {
      System.out.println("It's a week day ");

    }
  if(num >= 6 || num <=7)
    {
      System.out.println("Weekend ");

  }
  }









}
