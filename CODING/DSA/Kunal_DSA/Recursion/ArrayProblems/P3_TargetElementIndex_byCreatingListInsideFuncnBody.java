package ArrayProblems;

import java.util.ArrayList;

public class P3_TargetElementIndex_byCreatingListInsideFuncnBody { // // Return List without Arguments

    // ⭐️⭐️ IMP...

    static ArrayList<Integer> findAllIndex2(int[] arr, int target, int index) {

        // Each call gets its own list
        ArrayList<Integer> list = new ArrayList<>();

        // Nothing left to check
        if (index == arr.length) {
            return list;
        }

        // Check current element
        if (arr[index] == target) {
            list.add(index);
        }

        // Get answers from remaining elements
        ArrayList<Integer> ansFromBelowCalls = findAllIndex2(arr, target, index + 1);

        // Merge those answers into this list
        list.addAll(ansFromBelowCalls);        // addAll() is used to add all elemnts from one list to other.

        // Send complete answer to previous call
        return list;
    }

    public static void main(String[] args) {

        int[] arr = {5, 2, 5, 7, 5};

        ArrayList<Integer> ans = findAllIndex2(arr, 5, 0);

        System.out.println(ans); // [0, 2, 4]
    }
}