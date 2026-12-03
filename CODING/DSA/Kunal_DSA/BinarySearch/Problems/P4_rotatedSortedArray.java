package DSA.Kunal_DSA.BinarySearch.Problems;


// Lengthy soln as discussed in the notes :

public class P4_rotatedSortedArray {

    static int lc33(int[] arr, int target){
        int s = 0;
        int e = arr.length-1;

        int pivotIndx = 0;

        if(arr[s]<arr[e]) pivotIndx = e;
        else{
            pivotIndx = findPivot(arr, s, e);
        }

        int leftSearch = bs(arr, target, 0, pivotIndx);
        if(leftSearch!=-1) return leftSearch;
        else return bs(arr, target, pivotIndx+1, arr.length-1);

    }

    static int findPivot(int[] arr,int s, int e){
        while(s<e){
            int m = s + (e-s)/2;
            if(arr[m]>arr[m+1]) return m;
            else if(arr[m]<arr[m-1]) return m-1;
            else if(arr[s]<arr[m]) s = m+1;
            else if(arr[s]>arr[m]) e = m-1;
        }
        return -1;
    }

    static int bs(int[] arr, int target, int s, int e){
         while(s<=e){
            int m = s + (e-s)/2;
            if(target>arr[m]) s = m+1;
            else if(target<arr[m]) e = m-1;
            else return m;
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {4,5,6,7,0,1,2,3};
        int[] arr2 = {0,1,2,3,4,5,6,7};
        int[] arr3 = {3, 4, 5, 1, 2};
        int[] arr4 = {1};

        int target = 0;
        int target2 = 1;
        
        System.out.println(lc33(arr, target));
        System.out.println(lc33(arr4, target2));
        System.out.println(lc33(arr2, target));
    }
}

/*
 * WHY THIS CODE IS 100% SAFE AND WILL NEVER FAIL (LEETCODE 33 CONSTRAINTS):
 * 
 * 1. NO OUT-OF-BOUNDS CRASH ON arr[m-1]:
 *    - To get m = 0, we need s = 0 and e = 1.
 *    - For the code to reach the arr[m-1] check when m = 0, the first condition (arr[0] > arr[1]) must be false.
 *    - This implies arr[0] < arr[1]. But if arr[0] < arr[1], the main guard clause at the top (arr[s] < arr[e]) 
 *      would have already caught it, setting pivotIndx = e and bypassing findPivot() completely.
 *    - Therefore, the code never physically evaluates arr[-1].
 * 
 * 2. NO OUT-OF-BOUNDS CRASH ON arr[m+1]:
 *    - The loop uses a strict inequality condition (while (s < e)).
 *    - Due to integer division truncation, m = s + (e - s) / 2 will ALWAYS be strictly less than 'e'.
 *    - Since 'e' is at most arr.length - 1, m is at most arr.length - 2.
 *    - Therefore, m + 1 can never exceed arr.length - 1 (the final valid index).
 * 
 * 3. NO INFINITE LOOPS:
 *    - When the search space shrinks to a window of 2 elements (e = s + 1), m becomes exactly equal to s.
 *    - In a valid rotated sorted array with distinct numbers, this specific 2-element segment will 
 *      always contain the pivot/drop-off point (triggering case 1 or case 2).
 *    - If it's a normally increasing segment, it would have already been discarded by earlier iterations 
 *      or caught by the main method's top-level guard clause.
 */



