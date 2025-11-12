import java.util.Scanner;

public class pyramidABC {
  public static void main(String[] args) {
      try (Scanner sc = new Scanner(System.in)) {
          System.out.print("Enter the no of lines: ");
          int n = sc.nextInt();
          
          //char ch = 'A';
          for (int i = 0;i < n;i++) {
              //Space
              for (int j = 0;j< (n-i+1);j++) {
                  System.out.print(" ");
              }
              //Alphabets
              for (int k = 0;k < (2*i+1);k++) {
                for (char ch = 'A';ch <='A'+i;ch++) {
                  System.out.print(ch + " ");
                  //ch++;
                }
              }
              //Space
              for (int l = 0;l < (n-1);l++) {
                  System.out.print(" ");
              }
              
              System.out.println();
          }
      }
  }

}
  

