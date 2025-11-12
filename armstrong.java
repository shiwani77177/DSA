import java.util.Scanner;

public class armstrong {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      System.out.print("Enter the number: ");
      int n = sc.nextInt();

      int dup = n;
      int sum = 0;
      while (n > 0) {
        int lastdigit = n % 10;
        n = n / 10;
        sum = sum + (lastdigit*lastdigit*lastdigit);
      }

      if(sum == dup) {
        System.out.print("It is a armstrong number");
      }
      else {
        System.out.print("Not a armstrong number");
      }
      sc.close();
    }
  }
}

