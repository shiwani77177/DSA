import java.util.Scanner;

public class divisors {

  public static void main(String[] args) {
      try (Scanner sc = new Scanner(System.in)) {
          System.out.print("Enter the number: ");
          int n = sc.nextInt();
          
          for(int i = 1;i <= n;i++) {
              if (n % i== 0) {
                  System.out.println("Divisors are: " + i);
              }
          } }
  }
  
}
