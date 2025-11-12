import java.util.Scanner;

public class triangle123 {
  public static void main(String[] args) {
      try (Scanner sc = new Scanner(System.in)) {
        System.out.print("Enter the no of lines: ");
          int n = sc.nextInt();

          int num = 1;
          for (int i = 0;i < n;i++) {
            //int num = 0;
              for (int j = 0;j < (i+1);j++) {
                  System.out.print(num + " ");
                  num = num + 1;
              }
              System.out.println();
          }
      }
  }
  
}
