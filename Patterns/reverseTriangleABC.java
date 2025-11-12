import java.util.Scanner;

public class reverseTriangleABC {
  public static void main(String[] args) {
      try (Scanner sc = new Scanner(System.in)) {
          System.out.print("Enter the no of lines: ");
          int n = sc.nextInt();
          
          for (int i = 0;i < n;i++) {
              for (char ch ='A';ch < ('A'+n-i);ch++) {
                  System.out.print(ch + " ");
              }
              System.out.println();
          }
      }
    }
  
}
