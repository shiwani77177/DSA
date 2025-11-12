import java.util.Scanner;

public class triangleSameABC {
  public static void main(String[] args) {
      try (Scanner sc = new Scanner(System.in)) {
          System.out.print("Enter the no of lines: ");
          int n = sc.nextInt();
          
          
          for (int i = 0;i < n;i++) {
            char ch = (char)('A' + i);
            for (int j = 0;j <= i;j++) {
                System.out.print(ch + " ");
            }
              System.out.println();
          }
      }
  }
  
}
