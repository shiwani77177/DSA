import java.util.Scanner;

public class reverseRightTriangle {
  public static void main(String[] args) {
      try (Scanner scanner = new Scanner(System.in)) {
          System.out.print("Enter the no of lines: ");
          int n = scanner.nextInt();
          
          for (int i = 0;i < n;i++) {
              for (int j = 0;j < n-i;j++) {
                  System.out.print("* ");
              }
              System.out.println();
          }
      }
  }
  
}
