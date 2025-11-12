import java.util.Scanner;

public class gcd {

  public static void main(String[] args) {
      try (Scanner sc = new Scanner(System.in)) {
          System.out.print("Enter the first number: ");
          int a = sc.nextInt();
          System.out.print("Enter the second number: ");
          int b = sc.nextInt();
          
          while(a>0 && b>0) {
              if (a > b) {
                  a = a % b;
              } else {
                  b = b % a;
              }
          }
          if (a == 0) {
              System.out.print("GCD is = " + b);
          } else {
              System.out.print("GCD is = " + a);
          }
      }
  }
  
}
