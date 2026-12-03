package Strings.SubsetsProblem;

import java.util.ArrayList;
import java.util.List;

public class c3_SubSets_DuplicateElement {
    public static void main(String[] args) {
        int[] arr = {1,2,2};
        List<List<Integer>> ans = subset(arr);
        for(List<Integer> list : ans){
            System.out.println(list);
        }
    }

    static List<List<Integer>> subset(int[] arr){
        List<List<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());

        int start = 0;
        int end = 0;  // At start both start and end is zero bcoz empty subset

        for(int i=0; i<arr.length; i++){
            start = 0;
            // if current and previous element is same, s = e + 1;
            if(i>0 && arr[i]==arr[i-1]){  // it is to check in the given array that are there duplicate elements present or not : eg, arr = {1,2,2}
                // i>0 is necessary bcoz we are checking also for arr[i-1] so to avoid Index outofbound if i=0
                start = end + 1;  // As duplicate elmnt present in array so modify the start so we will not able to add element to previous set of subsets
            }
            end = outer.size() - 1;

            int n = outer.size();

            for(int j=start; j<n; j++){
                List<Integer> internal = new ArrayList<>(outer.get(j));
                internal.add(arr[i]);
                outer.add(internal);
            }
        }
        return outer;
    }
}
