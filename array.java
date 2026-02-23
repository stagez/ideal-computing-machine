import java.util.Scanner;
public class array {
    public static void main(String[] args){
      Scanner scanner = new Scanner(System.in);
      System.out.print("Enter the number of students ");
      int num = scanner.nextInt();
      scanner.nextLine();

      String students[] = new String[num];

      for(int m = 0; m < num; m++) {
        System.out.print("Enter student #" + (m+1) + " ");

        students[m] = scanner.nextLine();
      }
      for(int m = 0; m < num; m++) {
        System.out.print(students[m] + " ");
      }










    scanner.close();

  }


}
