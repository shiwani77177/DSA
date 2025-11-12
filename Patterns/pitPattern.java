import java.util.Scanner;

public class pitPattern {
  public static void main(String[] args) {
      try (Scanner sc = new Scanner(System.in)) {
          System.out.print("Enter the no of lines: ");
          int n = sc.nextInt();
          
          for (int i = 0; i < n; i++) {
              // Numbers (First Half)
              for (int j = 1; j <= i + 1; j++) {
                  System.out.print(j);
              }
              
              // Spaces
              for (int k = 0; k < 2 * (n - i - 1); k++) {
                  System.out.print(" ");
              }
              
              // Numbers (Second Half in reverse)
              for (int l = i + 1; l >= 1; l--) {
                  System.out.print(l);
              }
              
              System.out.println();
          }
      }
  }
}

