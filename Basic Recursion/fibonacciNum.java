import java.util.Scanner;

public class fibonacciNum {
  public static void main(String[] args) {
      try (Scanner sc = new Scanner(System.in)) {
          System.out.print("Enter the term number: ");
          int n = sc.nextInt();
          System.out.println("Fibonnaci number is = " + fib(n));
      }
  }

  static int fib(int n) {
    if (n == 0 || n == 1) {
      return n;
    }
    return fib(n-1) + fib(n-2);
  }
  
}
