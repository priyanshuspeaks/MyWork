package MegeAndQuickSort;

import java.util.Arrays;

public class C1_MergeSort_WithCopy {

    static int[] mergeSort(int[] arr){
        if(arr.length==1) return arr;

        int mid = arr.length/2;

        // Here we are are not passing the start and end index for each array making bcoz we are calculating 
        // the mid and directly passing the part of array as a new object (copy) upto the lenght that is required.

        // Arrays.copyOfRange(arr,start,end) -> creates the copy of arr (as a new object) and only upto the range we provide.
        // start is inclusive and end is exclusive.

        int[] leftPart = mergeSort(Arrays.copyOfRange(arr,0,mid));
        int[] rightPart = mergeSort(Arrays.copyOfRange(arr,mid,arr.length));
        
        return merge(leftPart, rightPart);

    }

    static int[] merge(int[] left, int[] right){
        int[] mix = new int[left.length + right.length]; // mix array will have elements of both left and right in sorted.

        // creating pointers:
        int i=0; // pointer to left array
        int j=0; // pointer to right array
        int k=0; // pointer to resultant mix array

        while(i<left.length && j<right.length){  // if any of the pointer (left or right array) is go outside (out of bound) we will stop
            if(left[i]<=right[j]){
                mix[k] = left[i];
                i++;
            }
            else if(left[i]>right[j]){
                mix[k] = right[j];
                j++;
            }
            k++;
        }

        // It may be possible that elements of one of the array (left or rt) is not completely filled in mix array bcoz other array goes out of bound.
        // so copy the remaining elements

        while(i<left.length){
            mix[k] = left[i];
            i++; k++;
        }

        while(j<right.length){
            mix[k] = right[j];
            j++; k++;
        }

        return mix;
    }
    public static void main(String[] args) {
        int[] arr = {8,3,4,12,5,6};
        int[] ans = mergeSort(arr);

        System.out.println(Arrays.toString(ans));
    }
}


// ⭐️⭐️ Time Complexity :

// First, understand what work Merge Sort is doing.
// At each level, the array is divided into multiple subarrays, but together those subarrays still contain all n elements.
//
// During merging, every element is processed once and placed into the mix array. Therefore, even though there are multiple merge()
// calls at a level, their total work is:
// n/2 + n/2 = n
// n/4 + n/4 + n/4 + n/4 = n
// n/8 + n/8 + ... = n
//
// So, the total work done at EACH level is O(n).
//
// The array is repeatedly divided into half until we reach arrays of size 1. Therefore, the number of levels is O(log n).
//
// Total Work = Work per level × Number of levels = O(n) × O(log n) = O(n log n)
//
// Therefore, the time complexity of Merge Sort is O(n log n).


        //             n elements
        //                │
        //          DIVIDE
        //                │
        //       ┌────────┴────────┐
        //       n/2              n/2
        //      /                   \
        //    ...                   ...
        //       └────────┬────────┘
        //                │
        //           MERGE LEVEL
        //                │
        //        total work = n
        //                │
        //           MERGE LEVEL
        //                │
        //        total work = n
        //                │
        //           MERGE LEVEL
        //                │
        //        total work = n
        //                │
        //                ↓
        //          log n levels


// ⭐️⭐️ Space Complexity :

// Merge Sort uses extra space mainly because new arrays are created during dividing and merging.
//
// Arrays.copyOfRange() creates new left and right arrays.Along one recursive path, their sizes decrease like:
// n + n/2 + n/4 + n/8 + ... ≈ 2n
//
// Therefore, the extra space used by these arrays is O(n).
//
// The merge() function also creates a mix array to store the merged elements. The largest mix array can contain n elements, 
// so it requires O(n) extra space.
//
// The recursion goes log n levels deep, so the recursion call stack requires O(log n) space.
//
// Total Space = O(n) + O(log n) = O(n)
// Therefore, the Space Complexity of this Merge Sort is O(n).
