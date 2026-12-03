package ArrayProblems;

public class P1_SortingArrayAsc {
    public static void main(String[] args) {
        int[] arr = {2,3,4,5,8,9,12,11};
        System.out.println(check(arr,0));
    }

    static boolean check(int[] arr, int current){
        if (arr.length == 0 || current == arr.length - 1) return true;
        // M#1 :
        // if(arr[current]>arr[current+1]) return false;
        // return check(arr,current+1);

        // M#2 :
        // If arr[current] <= arr[current+1] is false, Java stops and returns false immediately
        return arr[current] <= arr[current + 1] && check(arr, current + 1);
    }
}
