package questions;

import java.util.Scanner;

public class characterType {
  public static void main(String[] args){

    Scanner scanner = new Scanner(System.in);

    System.out.println("Enter the character");

    char chara = scanner.next().charAt(0);

    scanner.next();

    if((chara == ('a' )) || (chara == ('u' )) || (chara == ('e' )) || (chara == ('i' ))|| (chara == ('o'))) {

      System.out.print("The character is a vowel ");
    }
    else if((chara != ('a' )) || (chara != ('u' )) || (chara != ('e' )) || (chara != ('i' ))|| (chara != ('o'))){

     System.out.println("The character is a consonant");
    }
    else{
      System.out.println("not a letter");
    }


        scanner.close();
  }

}
