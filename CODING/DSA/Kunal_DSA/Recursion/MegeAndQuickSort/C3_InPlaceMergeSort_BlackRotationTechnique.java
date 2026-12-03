package MegeAndQuickSort;

import java.util.Arrays;

public class C3_InPlaceMergeSort_BlackRotationTechnique {

    // Main sorting function that the user calls
    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) return;
        divideAndSort(arr, 0, arr.length - 1);
    }

    /**
     * PHASE 1: THE MANAGER (Divide & Conquer)
     * Recursively splits the array into halves until it reaches base cases (size 1),
     * and then calls the in-place merge worker as the recursion unwinds.
     */
    private static void divideAndSort(int[] arr, int start, int end) {
        // Base case: A single element is already sorted
        if (start >= end) return;

        // Calculate the midpoint to divide the array
        int mid = start + (end - start) / 2;

        // Recursively sort the left and right halves
        divideAndSort(arr, start, mid);     // Left Subarray
        divideAndSort(arr, mid + 1, end); // Right Subarray

        // Both halves are now individually sorted. 
        // We call the in-place worker to fuse them together.
        inPlaceMerge(arr, start, mid, end);
    }

    /**
     * PHASE 2: THE WORKER (In-Place Merging using Block Rotation)
     * Fuses two adjacent sorted subarrays: arr[start...mid] and arr[mid+1...end]
     */
    private static void inPlaceMerge(int[] arr, int start, int mid, int end) {
        int left = start;      // Pointer tracking the Left Subarray
        int right = mid + 1;   // Pointer tracking the Right Subarray

        // Loop until either the left or right subarray is fully exhausted
        while (left <= mid && right <= end) {
            
            // Case 1: The element in the left half is in the correct position
            if (arr[left] <= arr[right]) {
                left++; // Just move the left pointer forward
            } 
            // Case 2: The element in the right half needs to move before the left element
            else {
                // BLOCK-ROTATION TECHNIQUE IN ACTION:
                // We have found a value at 'right' that is smaller than the value at 'left'.
                // Instead of moving just one element, we identify "blocks" to rotate.
                
                // 1. Identify Block A (The elements in the Left half that are LARGER than arr[right])
                //    Block A spans from the current 'left' pointer up to 'mid'.
                
                // 2. Identify Block B (Elements in the Right half that can be brought over together)
                //    To optimize, we check if subsequent elements in the right half are also smaller
                //    than arr[left]. This lets us rotate a larger block at once.
                int blockBEnd = right;
                while (blockBEnd + 1 <= end && arr[blockBEnd + 1] < arr[left]) {
                    blockBEnd++;
                }

                // Now we have our two adjacent blocks that need to swap places:
                // Block A: arr[left ... mid]
                // Block B: arr[right ... blockBEnd] (Note: right is always mid + 1 initially)
                
                // 3. Apply the TRIPLE REVERSAL TRICK to rotate Block A and Block B in-place:
                //    Example: Array is [Left Sorted Chunks | Block A | Block B | Right Sorted Chunks]
                //    Goal: Swap Block A and Block B without changing their internal relative order.
                
                reverse(arr, left, mid);         // Step i:   Reverse Block A
                reverse(arr, right, blockBEnd);   // Step ii:  Reverse Block B
                reverse(arr, left, blockBEnd);   // Step iii: Reverse the combined [Block A + Block B]
                
                // 4. Update Pointers after rotation:
                //    Block B has successfully moved to the front. 
                //    The number of elements we shifted is equal to the size of Block B.
                int blockBSize = blockBEnd - right + 1;
                
                // The new boundary of our left sorted section shifts forward by Block B's size
                left += blockBSize;
                // The midpoint of the total section also shifts forward by Block B's size
                mid += blockBSize;
                // Move the right pointer to the start of the remaining right subarray
                right = blockBEnd + 1;
            }
        }
    }

    /**
     * Helper function to reverse a section of the array in-place.
     * Uses strictly O(1) auxiliary space (just one primitive temp variable).
     */
    private static void reverse(int[] arr, int i, int j) {
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    // Driver code to test the implementation
    public static void main(String[] args) {
        int[] arr = {7, 2, 4, 9, 1, 3};

        sort(arr);

        System.out.println("\nSorted Array:" + Arrays.toString(arr));
       
    }
}
