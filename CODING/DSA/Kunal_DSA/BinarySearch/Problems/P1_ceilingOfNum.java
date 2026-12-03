package DSA.Kunal_DSA.BinarySearch.Problems;

public class P1_ceilingOfNum {

    // Ceiling = Smallest element in array that is >= target
    static int ceiling(int[] arr, int target) {
        // Edge Case: If target is greater than the greatest element in array, no ceiling exists
        if (target > arr[arr.length - 1]) {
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

        // When the loop terminates (s > e), 's' automatically points to the Ceiling element!
        return arr[s];
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 9, 14, 16, 18};
        int target = 15;
        System.out.println("Ceiling of " + target + " is: " + ceiling(arr, target));
    }
}































// public class P1_ceilingOfNum {

//     static int ceiling(int[] arr, int target) {
//         int s = 0;
//         int e = arr.length - 1;

//         if (target <= arr[s])
//             return arr[s];
//         if (target > arr[e])
//             return -1;

//         while (s <= e) {
//             int m = s + (e - s) / 2;
//             if (arr[m] == target)
//                 return arr[m];
//             else if (target > arr[m]) { // right side
//                 if (arr[m + 1] > target)
//                     return arr[m + 1];
//                 s = m + 1;
//             } else { // left side
//                 if (arr[m - 1] < target)
//                     return arr[m];
//                 e = m - 1;
//             }
//         }
//         return -1;
//     }

//     public static void main(String[] args) {
//         // Given array is sorted. If suppose not given a clear info then sort it first.
//         int[] arr = { 2, 3, 5, 9, 14, 16, 18 };
//         int target = 199;
//         System.out.println(ceiling(arr, target));
//     }
// }
