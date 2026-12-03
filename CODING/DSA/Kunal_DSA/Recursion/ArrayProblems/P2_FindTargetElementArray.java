package ArrayProblems;

import java.util.*;

public class P2_FindTargetElementArray {
    public static void main(String[] args) {
        int[] arr = {2,3,4,5,8,9,12,11,11,11};
        System.out.println(find(arr,0,11));
        System.out.println(returnIndex(arr,0,11));

        multipleIndex(arr,0,11);
        System.out.println(lst);

        List<Integer> lst2 = new ArrayList<>();
        System.out.println(multipleIndex2(arr, 0, 11, lst2));
    }

    // 👉Funcn - To return target element found or not

   static boolean find(int[] arr, int index, int target) {
    if(index == arr.length) return false; // moved out of array so returning
    // If arr[index] == target is true, it stops immediately and returns true!
    // Either check the current element is the target element if not (OR) find in remaining array.
    return arr[index] == target || find(arr, index + 1, target);
    }

    // 👉Funcn - To return index of target element

    static int returnIndex(int[] arr, int index, int target){
        if(index==arr.length) return -1;
        if(arr[index]==target) return index;
        return returnIndex(arr, index+1, target);
    }

    // 👉Funcn - To return all index of target element using ArrayList

    // Way#1: outside ArrayList

    static List<Integer> lst = new ArrayList<>();
    //NOTE:
    // 1. CLASS SCOPE: Declared inside the class, outside all methods. EVERY static method inside 'demo' can see and use this!
    // 2. We can't access this list if declared in main() function as its scoop is only to main(). lst get access bcoz decalred inside the class.
    static void multipleIndex(int[] arr, int index, int target){
        if(index==arr.length) return;
        if(arr[index]==target) lst.add(index);
        multipleIndex(arr, index+1, target);
    }

    // Way#2: Passing ArrayList in argument (Recommended)
    static List<Integer> multipleIndex2(int[] arr, int index, int target, List<Integer> lst){
        if(index == arr.length) return lst;
        if(arr[index] == target) lst.add(index);
        return multipleIndex2(arr, index + 1, target, lst);
    }
    // NOTE: There will multiple lst reference variable created every single time the funcn call
    // happen but all the ref variable will point to the same ArrayList object in heap.
    // Therefore adding to the same ArrayList using different ref variable during each funcn call.
}
