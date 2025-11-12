import java.util.Scanner;

public class rightTriangleSameNum {
  public static void main(String[] args) {
      try (Scanner scanner = new Scanner(System.in)) {
          System.out.print("Enter the no of lines: ");
          int n = scanner.nextInt();
          
          for (int i = 0;i < n;i++) {
              for (int j = 0;j < i + 1;j++) {
                  System.out.print(i+1 + " ");
              }
              System.out.println();
          }
      }
  }
  
}
