import java.util.Scanner;

public class countDigits {
  public static void main(String[] args) {
      try (Scanner sc = new Scanner(System.in)) {
          System.out.print("Enter the number: ");
          int n = sc.nextInt();
          
          int count = 0;
          while (n > 0) {
              int lastdigit = n % 10;
              count++;
              n = n / 10;
          }
          System.out.print("The number of digits is = " + count);
      }
  }
  
}
