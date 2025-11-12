import java.util.Scanner;

public class rightAngleTriangle {
  public static void main(String args[]) {
      try (Scanner scanner = new Scanner(System.in)) {
          System.out.print("Enter the value of n = ");
          int n = scanner.nextInt();
          
          for (int i = 0;i < n;i++) {
              for (int j = 0;j < i+1;j++) {
                  System.out.print("* ");
              }
              System.out.println();
          } 
        }
  }
  
}
