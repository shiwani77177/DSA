import java.util.Scanner;

public class sum {

  public static void main(String[] args) {
      try (Scanner sc = new Scanner(System.in)) {
          System.out.print("Enter the last number: ");
          int n = sc.nextInt();
          sumNum(n, 0);
      }
  }

  static void sumNum(int i,int sum) {
    if (i < 1) {
      System.out.println("Sum is = " + sum);
      return;
    }
    sumNum(i-1,sum+i);
  }
  
}
