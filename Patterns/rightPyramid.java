import java.util.Scanner;

public class rightPyramid {
  public static void main(String[] args) {
      try (Scanner scanner = new Scanner(System.in)) {
          System.out.print("Enter the no of lines: ");
          int n = scanner.nextInt();

          //Upper half from (1 to 5) lines
          for (int i = 0;i < n;i++) {
              for (int j = 0;j < (i+1);j++) {
                  System.out.print("* ");
              }
              System.out.println();
          }
          
          //Lower half which is the reverse portion
          for (int i = 1;i < n;i++) {
              for (int j = 0;j < (n-i);j++) {
                  System.out.print("* ");
              }
              System.out.println();
          }
      }
  }
  
}
