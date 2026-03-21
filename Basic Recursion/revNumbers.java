import java.util.Scanner;

public class revNumbers {
  public static void main(String[] args) {
      try (Scanner sc = new Scanner(System.in)) {
          System.out.print("Enter the value of n: ");
          int n = sc.nextInt();
          revNum(n,1);
      }
  }

  static void revNum(int i,int n) {
    if (i < 1) {
      return;
    }
    System.out.println(i);
    revNum(i-1, n-1);
  }
  
}
