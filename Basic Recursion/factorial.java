import  java.util.Scanner;

public class factorial {

  public static void main(String[] args) {
      try (Scanner sc = new Scanner(System.in)) {
          System.out.print("Enter the number: ");
          int n = sc.nextInt();
          System.out.println("Factorial is = " + (n*factNum(n-1)));
      }
  }

  static int factNum(int n) {
    if (n == 0) {
      return 1;
    }
    return n*factNum(n-1);
  }
  
}
