package MegeAndQuickSort;

import java.util.Arrays;

// Here we modify the original array but it is still not called InPlace merge sort 
// because the algo involves creation of mix array for every recursion calls

public class C2_MergeSort_WithIndices {

    static void mergeSort(int[] arr, int start, int end) {

        if (start >= end) return;

        int mid = start + (end - start) / 2;

        mergeSort(arr, start, mid);
        mergeSort(arr, mid + 1, end);

        merge(arr, start, mid, end);
    }

    static void merge(int[] arr, int start, int mid, int end) {

        int[] mix = new int[end - start + 1];

        int i = start;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= end) {

            if (arr[i] <= arr[j]) {
                mix[k] = arr[i];
                i++;
            } else {
                mix[k] = arr[j];
                j++;
            }
            k++;
        }

        while (i <= mid) {
            mix[k] = arr[i];
            i++;
            k++;
        }

        while (j <= end) {
            mix[k] = arr[j];
            j++;
            k++;
        }

        // This loop has one single job: to take the sorted results that you just resolved inside the
        // temporary mix array and permanently stamp them onto that specific portion of the original array (arr).

        for (int x = 0; x < mix.length; x++) {
            arr[start + x] = mix[x];
        }
    }

    public static void main(String[] args) {

        int[] arr = {8, 3, 4, 12, 5, 6};

        mergeSort(arr, 0, arr.length - 1);

        System.out.println(Arrays.toString(arr));
    }
}

