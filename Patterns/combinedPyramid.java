import java.util.Scanner;

public class combinedPyramid {
  public static void main(String[] args) {
      try (Scanner scanner = new Scanner(System.in)) {
          System.out.print("Enter the no of lines: ");
          int n = scanner.nextInt();
          
          //Upper part
          for (int i = 0;i < n;i++) {
              //Space
              for(int j = 0;j < (n-i-1);j++) {
                  System.out.print(" ");
              }
              //Star
              for(int k = 0;k < (2*i+1);k++) {
                  System.out.print("*");
              }
              //Space
              for(int l = 0;l < (n-i-1);l++) {
                  System.out.print(" ");
              }
              System.out.println();
          }
          
          //Lower part
          for (int i = 0;i < n;i++) {
              //Space
              for (int j = 0;j < i;j++) {
                  System.out.print(" ");
              }
              //Star
              for (int k = 0;k < (2*n-(2*i+1));k++) {
                  System.out.print("*");
              }
              //Space
              for (int l = 0;l < i;l++) {
                  System.out.print(" ");
              }
              System.out.println();
          }
      }
  }
}
