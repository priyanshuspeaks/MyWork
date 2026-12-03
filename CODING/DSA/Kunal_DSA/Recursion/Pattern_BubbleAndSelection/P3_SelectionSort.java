package Pattern_BubbleAndSelection;

import java.util.Arrays;

public class P3_SelectionSort {

    // 👉1️⃣ End swap selection sort

    static void selectionSort(int arr[], int end, int current, int maxIndx){
        if(end==0) return;

        if(current<=end){
            if(arr[current]>arr[maxIndx]){
            maxIndx= current;
            }
            selectionSort(arr,end,current+1,maxIndx);
        }
        else{
            // swap
            int temp = arr[maxIndx];
            arr[maxIndx] = arr[end];
            arr[end] = temp;

            selectionSort(arr,end-1,0,0); // move to next cycle 
        }
    }

    // 👉2️⃣ Start swap selection sort

    // s = the start index of the unsorted zone (the target slot to fill)
    // e = the end of the array (stays fixed at arr.length - 1)
    // p = the active scanning pointer moving through the array
    // minIndx = tracks the index of the smallest element found so far
    static void select(int[] arr, int s, int e, int p, int minIndx){
        // BASE CASE: If the start boundary reaches the end, the whole array is sorted
        if (s >= e) return;

        // If our scanning pointer 'p' hasn't reached the end of the array yet
        if (p <= e) {
            if (arr[p] < arr[minIndx]) {
                minIndx = p; // Update champion minimum index
            }
            // Move the scanning pointer forward
            select(arr, s, e, p + 1, minIndx);
        } 
        // Once the scanning pointer 'p' goes past 'e', the cycle is complete
        else {
            // SWAP with the start of the current zone ('s'), NOT index 0!
            int temp = arr[s];
            arr[s] = arr[minIndx];
            arr[minIndx] = temp;

            // MOVE TO NEXT CYCLE: Move 's' forward by 1. 
            // The next scan pointer starts at 's + 1', and we assume 's + 1' is our new minimum.
            select(arr, s + 1, e, s + 2, s + 1);
        }
    }

    public static void main(String[] args) {
        int[] arr = {43,34,3,1,9,123,23,345,45443};
        selectionSort(arr, arr.length-1,0,0);

        System.out.println(Arrays.toString(arr));

        int[] arr2 = {3, 2, 4, 1};

        // For Start Swap Selection Sort:
        // s = 0 (we want to fill index 0 first)
        // e = arr.length - 1 (scan all the way to the end)
        // p = 1 (start scanning from the second element)
        // minIndx = 0 (assume the first element is the minimum initially)
        select(arr2, 0, arr2.length - 1, 1, 0);

        System.out.println(Arrays.toString(arr2));
    }
}
