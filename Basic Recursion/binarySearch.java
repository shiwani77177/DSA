public class binarySearch {
    public static void main(String[] args) {
        int arr[] = {-1, 0, 3, 5, 9, 12};
        int target = 9;
        System.out.println("Target found at index = " + search(arr, target));
    }
     
    //User defined
    static int search(int[] arr, int target) {
        return binaryRecursive(arr, target, 0, arr.length - 1);
    }

    //Function to help user defined function
    static int binaryRecursive(int[] arr, int target, int start, int end) {
        if (start > end) {
            return -1; //target not found
        }
        int mid = start + (end - start) / 2;
        if (arr[mid] == target) {
            return mid;
        }
        if (arr[mid] < target) {
            return binaryRecursive(arr, target, mid + 1, end);
        } else {
            return binaryRecursive(arr, target, start, mid - 1);
        }
    }
}
  
