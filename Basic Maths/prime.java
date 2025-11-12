import java.util.Scanner;

public class prime {

  public static void main(String[] args) {
      try (Scanner sc = new Scanner(System.in)) {
          System.out.print("Enter the number: ");
          int n = sc.nextInt();
          
          int count = 0;
          for(int i = 1;i <= n;i++) {
              if (n % i == 0) {
                  count++;
              }
          }
          
          if(count == 2) {
              System.out.print("Number is a prime number");
          }
          else {
              System.out.print("Number is not a prime number");
          }
      }
  }

}
