package Pattern_BubbleAndSelection;

import java.util.Arrays;

public class P2_BubbleSort {

    // For Bubble Sort

    static void bubbleSort(int[] arr, int end, int current){
        if(end==0) return;
        if(current<end){
            if(arr[current]>arr[current+1]){
                int temp = arr[current];
                arr[current] = arr[current+1];
                arr[current+1] = temp;
            }
            bubbleSort(arr, end, current+1);
        }
        else{
            bubbleSort(arr, end-1, 0); // it will hit at end of  every cycle to go to next cycle 
            // while above base condn (end==0) will hit at the very end (only once).
        }
    }
    public static void main(String[] args) {
      
        int[] arr = {43,34,3,1,9,123};
        bubbleSort(arr, arr.length-1, 0);
        
        // for (int num : arr) {
        // System.out.print(num + " ");
        // }

        System.out.println(Arrays.toString(arr));
    }
}
 
