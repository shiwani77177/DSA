import java.util.Scanner;

public class numbers {
  public static void main(String[] args) {
      try (Scanner sc = new Scanner(System.in)) {
          System.out.print("Enter the number of times: ");
          int n = sc.nextInt();
          num(1,n);
      }
  }

  static void num(int i,int n) {
    if (i > n) {
      return;
    }
    System.out.println(i);
    num(i+1,n);
  }
}
