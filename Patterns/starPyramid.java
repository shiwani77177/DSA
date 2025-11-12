import java.util.Scanner;

public class starPyramid {
  public static void main(String[] args) {
      try (Scanner scanner = new Scanner(System.in)) {
          System.out.print("Enter the total no of lines: ");
          int n = scanner.nextInt();
          
          for (int i = 0;i < n;i++) {

            //Space

              for (int j = 0; j < (n - i - 1);j++) {
                  System.out.print(" ");
              }

              //Star

              for (int k = 0;k < (2*i+1);k++) {
                  System.out.print("*");
              }

              //Space

              for (int l = 0;l < (n-i - 1);l++) {
                  System.out.print(" ");
              }

            System.out.println();
          }
        
        }
  }
  
}
