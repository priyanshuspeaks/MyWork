package DSA.Kunal_DSA.BinarySearch;

// It is given to you that array is sorted. But not have information on whether Ascending or Descending

public class orderAgnosticBS {

    static int binarySearch(int[] arr, int target) {
        int s = 0;
        int e = arr.length - 1;
        // if(s>e) return -1;

        // To know whether array is sorted in Asc or Des, we have to compare :
        // if first element < last element => Ascending sorted
        // if first element > last element => Descending sorted

        boolean isAsc = arr[s] < arr[e];

        while (s <= e) {
            int m = s + (e - s) / 2;
            if (arr[m] == target) {
                return m;
            }
            if (isAsc) {
                if (target > arr[m]) {
                    s = m + 1;
                } else {
                    e = m - 1;
                }
            } else {  // single element in the array will also be tackled by this loop.
                if (target > arr[m]) {
                    e = m - 1;
                } else {
                    s = m + 1;
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {0, 2, 4, 6, 9, 11, 12, 14, 20, 36, 48};
        int[] arr2 = {100, 90, 80, 70, 60, 50, 10, 0};
        int target = 0;
        // Ascending order: (Output: 0)
        if (binarySearch(arr, target) != -1) 
            System.out.println("Element found at the index " + binarySearch(arr, target));
        else 
            System.out.println("Element not found");

        // Descending order: (Output: 7)
        if (binarySearch(arr2, target) != -1) 
            System.out.println("Element found at the index " + binarySearch(arr2, target));
        else 
            System.out.println("Element not found");
    }
}






