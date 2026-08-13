import java.util.Scanner;

public class linearSearch {
  public static void main(String[] args) {
      //Size of Array
      try (Scanner sc = new Scanner(System.in)) {
          //Size of Array
          System.out.print("Enter the size of the array: ");
          int size = sc.nextInt();
          int arr[] = new int[size];
          System.out.println("Enter the elements of the array: ");
          for(int i=0;i<arr.length;i++) {
              arr[i] = sc.nextInt();
          }
          System.out.println("The target element is at index = " + LinearSearch(arr, size));
      }
  }

  static int LinearSearch(int[] arr,int target) {
    for(int i = 0;i<arr.length;i++) {
      if(arr[i] == target) {
        return i;
      }
    }
    return -1;
  }
  
}
