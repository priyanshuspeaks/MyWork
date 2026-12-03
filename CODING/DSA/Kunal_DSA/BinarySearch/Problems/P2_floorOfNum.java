package DSA.Kunal_DSA.BinarySearch.Problems;

public class P2_floorOfNum {
    // Floor = Largest element in array that is <= target
    static int floor(int[] arr, int target) {
        // Edge Case: If target is smaller than the smallest element in array, no floor exists
        if (target < arr[0]) {
            return -1;
        }

        int s = 0;
        int e = arr.length - 1;

        while (s <= e) {
            int m = s + (e - s) / 2;

            if (target > arr[m]) {
                s = m + 1;
            } else if (target < arr[m]) {
                e = m - 1;
            } else {
                return arr[m]; // Exact match found
            }
        }

        // When the loop terminates (s > e), 'e' automatically points to the Floor element!
        return arr[e];
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 9, 14, 16, 18};
        int target = 17;
        System.out.println("Floor of " + target + " is: " + floor(arr, target));
    }
}


