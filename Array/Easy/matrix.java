public class matrix {
  public static void main(String[] args) {
    int[][] matrix = {
      {2,3,7,8,15},
      {6,9,10,11,23},
      {9,14,18,21,27},
      {10,16,19,22,30},
    };

    int rows = 3;
    int columns = 4;
    int target = 19;

    //Linear Search
    for (int i = 0; i <= 3;i++) {
      for (int j = 0;j <= 4;j++) {
        if(matrix[i][j] == target) {
          System.out.println(true);
          System.out.println("Row: " + i + " Column: " + j);
        }
      }
    }
-


  }
}