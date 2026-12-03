package DSA.Kunal_DSA.BinarySearch.Problems;

public class P6_rotatedSortedArray_WithDuplicatesElements {

    // Main LeetCode 33 / 81 interface method
    static int lc33(int[] arr, int target) {
        // Guard Clause: Instantly handle invalid, empty, or null array parameters safely
        if (arr == null || arr.length == 0) return -1;

        int s = 0;
        int e = arr.length - 1;

        // Find the peak/pivot index safely (works with or without duplicates)
        int pivotIndx = findPivot(arr, s, e);

        // If no pivot is found (-1), it means the array was never rotated at all!
        // Example: {1, 2, 3, 4, 5}. Just run a standard binary search on the whole array.
        if (pivotIndx == -1) {
            return bs(arr, target, 0, arr.length - 1);
        }

        // Optimization: If the pivot itself points to our target element, return it immediately.
        if (arr[pivotIndx] == target) {
            return pivotIndx;
        }

        // DECIDE WHICH HALFWAY SORTED SUB-ARRAY TO SEARCH:
        // Because the pivot divides the array into two separate sorted parts:
        // Example: {4, 5, 6, 7 (pivot)} and {0, 1, 2, 3}
        
        // If target >= start element, it CANNOT exist in the right half because all elements 
        // in the right half are strictly smaller than the start element. Search the left half.
        if (target >= arr[s]) {
            return bs(arr, target, 0, pivotIndx - 1);
        }

        // Otherwise, target is smaller than the start element. It must reside in the right half.
        return bs(arr, target, pivotIndx + 1, arr.length - 1);
    }

    // Safe Pivot Finder that handles both unique elements and duplicate elements
    static int findPivot(int[] arr, int s, int e) {
        while (s < e) {
            int m = s + (e - s) / 2;

            // CASE 1: Check if 'm' is the absolute peak element.
            // Condition: The element following 'm' must be smaller than 'm' (e.g., ... 7, 0 ...)
            // Safe Bounds Check: 'm < e' ensures we never look up an index out of bounds on the right.
            if (m < e && arr[m] > arr[m + 1]) {
                return m;
            }
            
            // CASE 2: Check if 'm - 1' is the absolute peak element.
            // Condition: If 'm' is smaller than 'm - 1', 'm' is the drop-off point, meaning 'm - 1' was the peak.
            // Safe Bounds Check: 'm > s' ensures we never evaluate a negative index like arr[-1].
            if (m > s && arr[m] < arr[m - 1]) {
                return m - 1;
            }

            // CASE 3: CRITICAL DUPLICATE FILTER (Prevents Infinite Loops)
            // If start, middle, and end elements are identical, regular inequality checks are blinded.
            // Example: {2, 2, 2, 2, 9, 2, 2} where s=0, m=3, e=6. They are all '2'.
            if (arr[s] == arr[m] && arr[m] == arr[e]) {
                
                // Safety Pre-Check for 's': Before moving 's' forward, check if 's' happens to be the peak.
                // If the element right after 's' is smaller, 's' is the peak! Return it immediately.
                if (s < e && arr[s] > arr[s + 1]) {
                    return s;
                }
                s++; // Safely step past the duplicate element at the start

                // Safety Pre-Check for 'e': Before moving 'e' backward, check if 'e - 1' happens to be the peak.
                // If 'e' is smaller than 'e - 1', then 'e - 1' is the peak! Return it immediately.
                if (e > s && arr[e] < arr[e - 1]) {
                    return e - 1;
                }
                e--; // Safely step past the duplicate element at the end
            }
            
            // CASE 4: DETERMINE IF THE PEAK LIES IN THE RIGHT HALF
            // Condition A: If arr[s] < arr[m], the left side is climbing naturally, so peak is further right.
            // Condition B: If arr[s] == arr[m] but arr[m] > arr[e], the left side matches but it hasn't crashed 
            // to the smaller numbers on the right end yet. The cliff/peak must still be in the right half.
            else if (arr[s] < arr[m] || (arr[s] == arr[m] && arr[m] > arr[e])) {
                s = m + 1; // Discard left half, jump to the right half
            } 
            
            // CASE 5: DETERMINE IF THE PEAK LIES IN THE LEFT HALF
            // If none of the above are true, the left side must contain the structural split/rotation cliff.
            else {
                e = m - 1; // Discard right half, jump to the left half
            }
        }
        return -1; // Return -1 if array is completely unrotated or uniformly flat
    }

    // Standard Binary Search
    static int bs(int[] arr, int target, int s, int e) {
        while (s <= e) {
            int m = s + (e - s) / 2;
            
            if (target > arr[m]) {
                s = m + 1; // Target is larger, look right
            } else if (target < arr[m]) {
                e = m - 1; // Target is smaller, look left
            } else {
                return m;  // Target found! Return its exact index position
            }
        }
        return -1; // Return -1 if the target is entirely missing from the array range
    }

    public static void main(String[] args) {
        // Test Case 1: Standard Rotated Array (No duplicates)
        int[] arr1 = {4, 5, 6, 7, 0, 1, 2, 3};
        
        // Test Case 2: Unrotated Array
        int[] arr2 = {0, 1, 2, 3, 4, 5, 6, 7};
        
        // Test Case 3: Rotated Array with Duplicates (The one that froze your old code!)
        int[] arr7 = {2, 2, 2, 2, 9, 2, 2};
        
        int target = 9;

        System.out.println("Result for arr1 (target 9): " + lc33(arr1, target)); // Expected: -1
        System.out.println("Result for arr2 (target 9): " + lc33(arr2, target)); // Expected: -1
        System.out.println("Result for arr7 (target 9): " + lc33(arr7, target)); // Expected: 4 (Success!)
    }
}
