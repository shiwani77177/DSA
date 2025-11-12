public class squarePattern  {
  public static void main(String[] args) {
    
    for (int i = 0; i < 4; i++) {          // rows
      for (int j = 0; j < 4; j++) {        // columns
        System.out.print("* ");
      }
      System.out.println();                // go to next line after row
    }
  }
}