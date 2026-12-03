package DSA.Kunal_DSA.CyclicSort;

import java.util.Arrays;

public class cyclicSort {
    public static void main(String[] args) {
        int[] arr = {3,5,2,1,4};
        // ✨⭐️ int[] arr = {3,2,3,4,6,5};  // can't sort array if contain duplicate elements
        // but it truely exceptional to find missing or duplicates elemnts using cyclic sort in O(n)
        int n = arr.length;

        int i = 0;
        while (i < arr.length) {
            int correctIndex = arr[i] - 1;
            // Swap only if the element at correctIndex is NOT equal to arr[i]
            if (arr[i] != arr[correctIndex]) {
                int temp = arr[i];
                arr[i] = arr[correctIndex];
                arr[correctIndex] = temp;
            } else {
                i++; // Move ahead if element is already in place or if it's a duplicate
            }
        }


        System.out.println(Arrays.toString(arr));
    }
}



