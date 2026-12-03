package MegeAndQuickSort;

// Quick sort is also divide and conquer so we have to divide the array from a point every single time when we call a function.
// That point or say element is called Pivot element. 
// Step-1 : 
// Choose the pivot element.
// Step-2 : Partitoning (placing it at its correct position and making left & right sorted part)
// All elemnts left of pivot <= Pivot  &&  All elemnts right of pivot >= Pivot  => This is known as Partitoning.
// If anytime codn violets on both side : Swap them

// we do this bcoz at anytime pivot se chote elemnts always sortig k baad left m he rhenge and similar for right. So we are doing this for every cycle.
// And jo 2 sorted part (left & right of pivot) mile at each cycle (bcoz of Partitoning) usko recursion sambhal lega.

public class QuickSort {

    static int partition(int[] arr, int s, int e) {
        // pivot element index - starting, ending, middle or random element.
        // here we are choosing starting elemnt

        int pivotElement = arr[s];

        // Placing pivot element at correct position by - Count based approach.
        // Count the number of elements that are less then pivot element then correct index of pivot = count

        int count = 0;
        for(int i = s + 1; i <= e; i++){   // NOTE : s+1 bcoz pivotElement can't count itself!
            if(arr[i] < pivotElement) count++;
        }
        // Placing pivot element at its correct position:
        int correctPosn = s + count;
        // swap
        int temp = arr[s];
        arr[s] = arr[correctPosn];
        arr[correctPosn] = temp;

        // Now left & right m make sure krna h ke pivot se choote and bare elemnts ho
        // for this we need to swap when voilation occur on both sides - if any of i & j
        // pointer cross correctPosn then no swap happen so we stop as we done.
 
        int i = s;
        int j = e;

        while (i < correctPosn && j > correctPosn) {
            // left part m jitne bhe shi elemnts h unko ignore kro and i ko aage badhao
            while (arr[i] < arr[correctPosn])
                i++;

            // right part m jitne bhe shi elemnts h usko ignore kro and j ko peeche badhao
            while (arr[j] > arr[correctPosn])
                j--;

            // Aab pointer voilated index pe hoga dono taraf so swap krdo
            if(i < correctPosn && j > correctPosn) { // condn checked again as none of side should cross correctPosn
                int temp2 = arr[i];
                arr[i] = arr[j];
                arr[j] = temp2;
                i++;
                j--;
            }
        }

        return correctPosn;
    }

    static void quickSort(int[] arr, int s, int e) {
        // It stops when the array has one element (start == end). 
        // And It stops when the array is empty, out of range (start > end).
        if (s >= e) return;

        // Selecting the pivot elemnt and doing Partitioning by calling partition() and
        // at end also getting the index of pivot elemnt for next recursive call.
        int pivotIndex = partition(arr, s, e);

        // left part recursion sort krega
        quickSort(arr, s, pivotIndex - 1);

        // right part recusrsion sort krega
        quickSort(arr, pivotIndex + 1, e);

    }

    public static void main(String[] args) {

        // int[] arr = { 2, 1, 6, 10, 4, 1, 3, 9, 7 };
        int[] arr = {2,3,8,9,7,10,11,12,13,14};
        quickSort(arr, 0, arr.length - 1);

        for (int nums: arr)
            System.out.print(nums + " ");

    }
}
