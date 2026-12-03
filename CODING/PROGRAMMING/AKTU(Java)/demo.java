import java.util.*;
public class demo {

    static int search(int[] arr, int target, int s, int e){
        if(s>e) return -1;
        int mid = s + (e-s)/2;
        if(target==arr[mid]) return mid;
        else if(target>arr[mid]) return search(arr,target,mid+1,e);
        else return search(arr,target,s,mid-1);

    }
    public static void main(String[] args) {
       int[] arr = {10,20,30,40,50,60,70,80,90,100,111,222,333,444,999};
        int target = 999;

        int start = 0;
        int end = arr.length-1;

        System.out.println(search(arr,target,start,end));
    
    }
}

 