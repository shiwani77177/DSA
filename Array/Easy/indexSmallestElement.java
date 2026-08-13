import java.util.Scanner;

public class indexSmallestElement {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      System.out.print("Enter the size of array: ");
      int size = sc.nextInt();
      int arr[] = new int[size];
      System.out.println("Enter the elements of an array: ");
      for(int i = 0;i < arr.length;i++) {
        arr[i] = sc.nextInt();
      }
      System.out.println("Smallest element index = " + indexSmallest(arr));
    }
  }

  static int indexSmallest(int[] arr) {
    int smallest = arr[0];
    for(int i = 1;i < arr.length;i++) {
      if (arr[i] < smallest) {
        smallest = arr[i];
      }
    }
    return 0;
  }
}
