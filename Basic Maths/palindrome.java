import java.util.Scanner;

public class palindrome {
  public static void main(String[] args) {
      try (Scanner sc = new Scanner(System.in)) {
          System.out.print("Enter the number: ");
          int n = sc.nextInt();
          
          int dup = n;
          int revNum = 0;
          while (n > 0) {
              int lastdigit = n % 10;
              n = n / 10;
              revNum = (revNum * 10) + lastdigit;
          }
          
          if (revNum == dup) {
              System.out.print("The given number is a palindrome");
          }
          else {
              System.out.print("The given number is not a palindrome");
          }
      }
  }
  
}
