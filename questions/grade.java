package questions;


import java.util.Scanner;
class grade {
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter the mark of the student ");
    int num = scanner.nextInt();
    scanner.nextLine();
    if(num >= 40) {
      System.out.println(num +  " Pass");
    }
    if(num <= 40){
      System.out.println("The number is " + num + " fail");
    }

    scanner.close();

    }

  }





