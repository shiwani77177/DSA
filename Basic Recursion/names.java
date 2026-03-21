import java.util.Scanner;

public class names {
  public static void main(String[] args) {
      try (Scanner sc = new Scanner(System.in)) {
        System.out.print("Enter the number of times: ");
        int n = sc.nextInt();
        name(1, n);
      }
  }

  static void name(int i,int n) {
    if (i > n) {
      return;
    }
    System.out.println("Shiwani");
    name(i + 1,n);
  }

}