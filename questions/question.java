package questions;
import java.util.Scanner;
  public class question {
    public static void main(String[] args){
      Scanner scanner = new Scanner(System.in);
      System.out.print("Enter the number ");
      int num = scanner.nextInt();
      scanner.nextLine();
      if(num % 2 == 0){
        System.out.print("The number is even ");

      }
      else {
        System.out.print("The number is odd ");
      }



      scanner.close();

  }

}
