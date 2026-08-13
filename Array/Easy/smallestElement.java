import java.util.Scanner;

public class smallestElement {
  public static void main(String[] args) {
      try (Scanner sc = new Scanner(System.in)) {
        //Array Size
          System.out.print("Enter the size of the array: ");
          int size = sc.nextInt();
          int arr[] = new int[size];
          //Array Elements
          System.out.println("Enter the elements of the array: ");
          for (int i = 0;i<arr.length;i++) {
              arr[i] = sc.nextInt();
          }
          
          //int arr[] = {5,15,22,1,-15,24};
          System.out.println("Smallest element found is = " + smallest(arr));
      }
  }

  static int smallest(int[] arr) {
    int smallest = arr[0];
    for (int i = 1;i < arr.length;i++) {
      if (arr[i] < smallest) {
        smallest = arr[i];
      }
    }
    return smallest;
  }
}

