package Strings.SubsetsProblem;

import java.util.ArrayList;
import java.util.List;

public class c2_SubSet_withIneration {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3 };

        List<List<Integer>> ans = subset(arr);

        for (List<Integer> list : ans) {
            System.out.println(list);
        }
    }

    // Returns all subsets (Power Set) of arr iteratively
        static List<List<Integer>> subset(int[] arr) {
        List<List<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>()); // initial empty subset []

        // Given array ke elements me traverse karke, har element ko one by one outer ke existing subsets me add karenge
        for (int nums : arr) { 
            int n = outer.size(); // number of existing subsets before adding current number
            
            for (int i = 0; i < n; i++) {
                // Copy existing subset (un subsets ki copy jo pehle se outer me hain)
                List<Integer> internal = new ArrayList<>(outer.get(i)); 
                
                // Add current number to this copied subset
                internal.add(nums); 
                
                // Add new subset back into outer
                outer.add(internal); 
            }
        }

        return outer;
    }

}


