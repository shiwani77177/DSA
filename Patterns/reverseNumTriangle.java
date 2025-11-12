import java.util.Scanner;

public class reverseNumTriangle {
  public static void main(String[] args) {
      try (Scanner scanner = new Scanner(System.in)) {
          System.out.print("Enter the no of lines: ");
          int n = scanner.nextInt();
          
          for (int i = 0;i < n;i++) {
              for (int j = 1;j < n-i+1;j++) {
                  System.out.print(j + " ");
              }
              System.out.println();
          }
      }
  }
  
}
