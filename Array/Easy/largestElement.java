import java.util.Scanner;

public class largestElement {

  public static void main(String[] args) {
      try (Scanner sc = new Scanner(System.in)) {
          System.out.print("Enter the size of the array: ");
          int size = sc.nextInt();
          int arr[] = new int[size];
          System.out.println("Enter the elements of the array: ");
          for (int i = 0;i<arr.length;i++) {
              arr[i] = sc.nextInt();
          }
          System.out.println("Largest element = " + largest(arr));
      }
  }

  static int largest(int[] arr) {
    int largest = arr[0];
    for(int i = 0;i < arr.length;i++) {
      if (arr[i] > largest) {
        largest = arr[i];
      }
    }
    return largest;
  }
}
