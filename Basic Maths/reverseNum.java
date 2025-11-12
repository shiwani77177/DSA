import java.util.Scanner;

public class reverseNum {
  public static void main(String[] args) {
      try (Scanner sc = new Scanner(System.in)) {
          System.out.print("Enter the number: ");
          int n = sc.nextInt();
          
          int revNum = 0;
          while (n != 0) {
              int lastdigit = n % 10;
              n = n / 10;
              revNum = (revNum * 10) + lastdigit;
          }
          System.out.print("The reverse of the number is = " + revNum);
      }
  }
  
}
