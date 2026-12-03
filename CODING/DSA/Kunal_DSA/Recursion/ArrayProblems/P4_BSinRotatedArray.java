package ArrayProblems;

import java.lang.annotation.Target;

public class P4_BSinRotatedArray {
    public static void main(String[] args) {
        int[] arr = {5,6,7,8,9,1,2,3};
        int target = 1;
        System.out.println(search(arr, target, 0, arr.length-1));
    }

    // ⭐️⭐️Concept - Remember this:
    // In a rotated sorted array, one half is always sorted. Find the sorted half, 
    // check whether the target can lie inside it, and decide which half to search. And repeat it..

    //                 Find m (mid)
    //                    │
    //              arr[m] == target?
    //               /           \
    //             YES            NO
    //              ↓              ↓
    //            DONE       Find sorted half
    //                           │
    //          ┌────────────────┴────────────────┐
    //          ↓                                 ↓
    //    LEFT is sorted                    RIGHT is sorted
    //          │                                 │
    //    Target in left?                   Target in right?
    //      /       \                         /       \
    //    YES       NO                      YES       NO
    //     ↓         ↓                       ↓         ↓
    //   LEFT      RIGHT                   RIGHT      LEFT


    // OR think like this :

    //                Find middle
    //                   ↓
    //         Is left half sorted?
    //              ↙         ↘
    //            YES          NO
    //             ↓            ↓
    //    Is target in       Right half
    //    left range?         is sorted
    //       ↙    ↘            ↓
    //     YES     NO     Is target in
    //      ↓       ↓     right range?
    //    LEFT    RIGHT      ↙    ↘
    //                     YES     NO
    //                      ↓       ↓
    //                    RIGHT    LEFT

    static int search(int[] arr, int target, int s, int e) {

        // Search range is empty
        if (s > e) {
            return -1;
        }

        // Find middle
        int m = s + (e - s) / 2;

        // Target found
        if (arr[m] == target) {
            return m;
        }

        // From this we can conclude that Left half is sorted (bcoz as numbers are in inc way only and if start is less then mid so sorted)
        if (arr[s] <= arr[m]) {

        // Target lies in sorted left half
        if (target >= arr[s] && target <= arr[m]) {
            return search(arr, target, s, m - 1);
        } 
        // Otherwise search right half
        else {
            return search(arr, target, m + 1, e);
        }
    }

    // Note now these code (down) will only execute if above if in line 69 will fail, if that if will run then down code will not able to run 
    // bcoz of return statement in aboce if as that particulat function call will end there and not go down further
    // you can also put these down code in else block.

        // Right half is sorted
        if (target >= arr[m] && target <= arr[e]) {
            return search(arr, target, m + 1, e);
        }

        // Otherwise search left half (bcoz only this case left i.e, right part is sorted and target is in left side)
        return search(arr, target, s, m - 1);

    }
}
