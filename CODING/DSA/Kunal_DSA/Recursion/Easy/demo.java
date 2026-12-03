package Easy;

import java.util.ArrayList;
import java.util.List;

public class demo {
    static List<Integer> returnIndex(int[] arr, int curr, int target, List<Integer> ans){
        if(curr==arr.length) return ans;
        if(arr[curr]==target) ans.add(curr);
        return returnIndex(arr, curr+1, target, ans);
    }

    public static void main(String[] args) {
        int[] arr = {10,30,40,50,80,70,50,90,50,50};
        int target = 50;

        List<Integer> ans = new ArrayList<>();
        returnIndex(arr, 0, target, ans);

        System.out.println(ans);

    }
}
