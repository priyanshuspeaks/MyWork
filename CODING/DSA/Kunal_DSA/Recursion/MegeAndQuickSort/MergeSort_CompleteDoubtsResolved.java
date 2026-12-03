package MegeAndQuickSort;

import java.util.Arrays;

// Complete recursion tree :  n
/* 
                                A
                        mergeSort(0,4)
                        [5,4,3,2,1]
                                |
                    ┌─────────┴─────────┐
                    ↓                   ↓
                    B                     C
            mergeSort(0,2)        mergeSort(3,4)
                [5,4,3]               [2,1]
                    |                     |
                ┌───┴───┐             ┌───┴───┐
                ↓       ↓             ↓       ↓
                D         E            F         G
            ms(0,1)    ms(2,2)      ms(3,3)    ms(4,4)
            [5,4]       [3]          [2]        [1]
              |           |            |          |
            ┌─┴─┐         |            |          |
            ↓   ↓         ↓            ↓          ↓
            H    I
        ms(0,0) ms(1,1)
            [5]     [4]


                ↓ RETURN FROM RECURSION + MERGING ↓


           H + I
          [5] [4]
            \ /
             ↓
        merge(0,0,1)
            ↓
          [4,5]
            |
            ↓
            D is now sorted
            [4,5]
            |
            +─────── E = [3]
                        ↓
                    merge(0,1,2)
                        ↓
                    [3,4,5]
                        |
                        ↓
                    B is now sorted


        ────────────────────────────────────────────────────────────────


            F = [2]          G = [1]
                \              /
                \            /
                 ↓          ↓
                merge(3,3,4)
                        ↓
                      [1,2]
                        |
                        ↓
                C is now sorted


        ────────────────────────────────────────────────────────────────


                    B = [3,4,5]
                            \
                             \
                            +───────+
                                    |
                    C = [1,2]       |
                            \       |
                             \      |
                            +────────+
                                ↓
                            merge(0,2,4)
                                ↓
                            [1,2,3,4,5]
                                |
                                ↓
                            A is DONE

*/

/* 

        A  mergeSort(0,4)
        ↓
        B  mergeSort(0,2)
        ↓
        D  mergeSort(0,1)
        ↓
        H  mergeSort(0,0) → return
        ↓
        I  mergeSort(1,1) → return
        ↓
        merge(0,0,1)
        ↓
        [4,5]
        ↓
        E  mergeSort(2,2) → return
        ↓
        merge(0,1,2)
        ↓
        [3,4,5]
        ↓
        B returns
        ↓
        C  mergeSort(3,4)
        ↓
        F  mergeSort(3,3) → return
        ↓
        G  mergeSort(4,4) → return
        ↓
        merge(3,3,4)
        ↓
        [1,2]
        ↓
        C returns
        ↓
        merge(0,2,4)
        ↓
        [1,2,3,4,5]
        ↓
        A returns

*/

public class MergeSort_CompleteDoubtsResolved {

    /*
     * MERGE SORT - MASTER NOTES
     *
     * IMPORTANT:
     *
     * This version does NOT create separate left/right arrays using Arrays.copyOfRange(). It keeps using the SAME original array.
     *
     * start and end tell recursion which portion of the ORIGINA array it should work on.
     *
     * Example:
     * arr = [8,3,4,12,5,6]
     *        0 1 2  3 4 5
     *
     * mergeSort(arr, 3, 4)
     *
     * means: "Work on indexes 3 to 4 of the ORIGINAL array."
     * It does NOT create a new [12,5] array.
     
     * RECURSION RULE:
     *
     * When a function calls another function:
     *
     *     current function PAUSES
     *             ↓
     *     child function executes completely
     *             ↓
     *     control returns to the parent
     *             ↓
     *     parent continues from the NEXT line
     *
     * Therefore:
     *     mergeSort(left);
     *     mergeSort(right);
     *     merge(...);
     *
     * means:
     *     1. Completely sort left.
     *     2. Completely sort right.
     *     3. THEN merge them.
     *
     * KEY VISUALIZATION:
     *     Going DOWN recursion → DIVIDE
     *     Coming BACK UP       → MERGE
     *
     * The array mostly doesn't change while going down.
     * merge() changes the array while recursion comes back up.
     */

    static void mergeSort(int[] arr, int start, int end) {

        /*
         * BASE CASE:
         * start == end → only one element → already sorted.
         * start > end → invalid/empty range.
         * Therefore:
         *     if (start >= end) return;
         */
        if (start >= end) return;

        /*
         * MID:
         * mid is an ACTUAL INDEX in the ORIGINAL array.
         *
         *     mid = start + (end - start) / 2
         *
         * Don't forget the "start +".
         *
         * Example:
         *     start = 3, end = 4
         *     mid = 3 + (4 - 3) / 2
         *         = 3
         *
         * Java integer division:
         *     1 / 2 = 0
         */

        int mid = start + (end - start) / 2;

        /*
         * FIRST: sort LEFT half.
         *
         * Current function PAUSES here until this recursive call completely finishes.
         */

        mergeSort(arr, start, mid);

        /*
         * SECOND: sort RIGHT half.
         *
         * This line executes only after the LEFT recursive call has completely returned.
         */

        mergeSort(arr, mid + 1, end);

        /*
         * THIRD: merge.
         *
         * This executes only after BOTH halves are sorted.
         *
         * This is why merge() happens while recursion comes BACK UP.
         *
         * Example:
         *     [3,4,5 | 1,2]
         *      sorted   sorted
         *         ↓ merge
         *     [1,2,3,4,5]
         */

        merge(arr, start, mid, end);
    }

    static void merge(int[] arr, int start, int mid, int end) {

        /*
         * mix temporarily stores the sorted result.
         *
         * Why?
         * If we directly overwrite arr while comparing, we could destroy elements that we still need.
         *
         * So:
         *     arr → read from here
         *     mix → build sorted result here
         *     arr → finally write mix back here
         *
         * IMPORTANT:
         * This is not truly O(1)-space Merge Sort because mix uses O(n).
         */

        int[] mix = new int[end - start + 1];

        /*
         * POINTERS:
         *
         * i → current element of LEFT half
         * j → current element of RIGHT half
         * k → next position in mix
         *
         * i starts at start.
         * j starts at mid + 1.
         * They are indexes in the ORIGINAL array.
         *
         * k starts at 0 because mix is a NEW array.
         */

        int i = start;
        int j = mid + 1;
        int k = 0;

        /*
         * Compare the FRONT elements of both sorted halves.
         *
         * Why only the front?
         * Because both halves are already sorted.
         * Therefore the smallest remaining element must be at the front of one of the two halves.
         *
         * Each comparison places one element into mix.
         */

        while (i <= mid && j <= end) {

            if (arr[i] <= arr[j]) {
                mix[k] = arr[i];
                i++;
            } else {
                mix[k] = arr[j];
                j++;
            }

            k++;
        }

        /*
         * One side is now empty.
         *
         * No more comparisons are needed.
         *
         * Why?
         * The remaining side is already sorted, so simply copy its remaining elements.
         */

        while (i <= mid) {
            mix[k] = arr[i];
            i++;
            k++;
        }

        while (j <= end) {
            mix[k] = arr[j];
            j++;
            k++;
        }

        /*
         * IMPORTANT:
         *
         * Until now, the ORIGINAL arr has NOT been changed by this merge. The sorted result exists inside mix.
         *
         * Now copy mix BACK into the correct portion of arr.
         *
         *     arr[start + x] = mix[x]
         *
         * Why "start + x" instead of "arr[x]"?
         *
         * Because the merge might be working on a portion that starts somewhere other than index 0.
         *
         * Example:
         *     start = 3
         *     mix = [1,2]
         *
         * We need:
         *     arr[3] = mix[0]
         *     arr[4] = mix[1]
         *
         * NOT arr[0] and arr[1].
         *
         * This is because start/end are ORIGINAL ARRAY indexes.
         */

        for (int x = 0; x < mix.length; x++) {
            arr[start + x] = mix[x];
        }
    }

    public static void main(String[] args) {

        int[] arr = {8, 3, 4, 12, 5, 6};

        /*
         * Start recursion on the entire original array.
         *
         * start = 0
         * end = arr.length - 1
         */

        mergeSort(arr, 0, arr.length - 1);

        System.out.println(Arrays.toString(arr));
    }

    /*
     * ================================================================
     * RECURSION + ARRAY VISUALIZATION
     * ================================================================
     *
     * For:
     *     [5,4,3,2,1]
     *
     * GOING DOWN:
     *     [5,4,3,2,1]
     *          ↓
     *       [5,4,3] [2,1]
     *          ↓       ↓
     *       [5,4] [3] [2] [1]
     *          ↓
     *       [5] [4]
     *
     * Nothing is actually sorted yet.
     *
     * COMING BACK UP:
     *     [5] + [4]
     *         ↓
     *     [4,5]
     *
     *     [4,5] + [3]
     *         ↓
     *     [3,4,5]
     *
     *     [2] + [1]
     *         ↓
     *     [1,2]
     *
     *     [3,4,5] + [1,2]
     *         ↓
     *     [1,2,3,4,5]
     *
     * Therefore:
     *     DOWN  → divide
     *     UP    → merge + modify original array
     *
     * ================================================================
     * RECURSION EXECUTION TRICK
     * ================================================================
     *
     * Never imagine the recursion tree simply executing top-to-bottom.
     *
     * Think:
     *     CALL
     *      ↓
     *     PAUSE
     *      ↓
     *     CHILD CALL
     *      ↓
     *     CHILD FINISHES
     *      ↓
     *     RETURN TO PARENT
     *      ↓
     *     NEXT LINE
     *
     * In Merge Sort:
     *     recursive calls → go DOWN
     *     merge()          → happens on the way UP
     *
     * ================================================================
     * ARRAY CHANGES
     * ================================================================
     *
     * Example [5,4,3,2,1]:
     *     [5,4,3,2,1]
     *          ↓ merge(0,0,1)
     *     [4,5,3,2,1]
     *          ↓ merge(0,1,2)
     *     [3,4,5,2,1]
     *          ↓ merge(3,3,4)
     *     [3,4,5,1,2]
     *          ↓ merge(0,2,4)
     *     [1,2,3,4,5]
     *
     * ================================================================
     * COMPLEXITY
     * ================================================================
     *
     * TIME:
     *
     * Every level processes all n elements during merging.
     *
     *     Work per level = O(n)
     *
     * Array keeps dividing by 2:
     *     n → n/2 → n/4 → ... → 1
     *
     *     Number of levels = O(log n)
     *
     * Therefore:
     *     O(n) × O(log n)
     *     = O(n log n)
     *
     * SPACE:
     *     mix array       → O(n)
     *     recursion stack → O(log n)
     *
     * Therefore:
     *     O(n) + O(log n)
     *     = O(n)
     *
     * FINAL MENTAL MODEL:
     *     mergeSort()
     *         ↓
     *     "Break the problem"
     *         ↓
     *     smaller problems
     *         ↓
     *     single elements
     *         ↓
     *     return upward
     *         ↓
     *     merge()
     *         ↓
     *     modify original array
     *         ↓
     *     larger sorted portions
     *         ↓
     *     final sorted array
     *
     * ================================================================
     */

}


// 👉 Extra things (Not that much imp. But you can look at once) :

/*
 * ================================================================
 * MERGE WORK / TIME COMPLEXITY DETAIL
 * ================================================================
 *
 * While merging n total elements:
 *
 *     1. Comparisons:
 *        At most n - 1 comparisons are needed.
 *
 *        Why not n?
 *        After n - 1 elements have been placed, only ONE element
 *        remains. Since the remaining portion is already sorted,
 *        that last element can be copied without another comparison.
 *
 *
 *     2. Copies:
 *        Every one of the n elements is placed into mix exactly once.
 *
 *        Therefore:
 *
 *            comparisons → O(n)
 *            copies      → O(n)
 *            pointer work → O(n)
 *
 *        Total merge work:
 *
 *            O(n) + O(n) + O(n)
 *            = O(n)
 *
 *
 * IMPORTANT:
 *
 * Time complexity considers the TOTAL significant work:
 * comparisons + assignments/copies + pointer movements, etc.
 *
 * We don't calculate only the number of comparisons or only the
 * number of copies.
 *
 *
 * ================================================================
 * WHY WORK AT EACH RECURSION LEVEL IS O(n)
 * ================================================================
 *
 * At one level, there are multiple merge() calls.
 *
 * But together, those merge() calls process ALL n elements.
 *
 * Example for n = 8:
 *
 *     Level 1:
 *         4 + 4 = 8
 *
 *     Level 2:
 *         2 + 2 + 2 + 2 = 8
 *
 *     Level 3:
 *         1 + 1 + 1 + 1 + 1 + 1 + 1 + 1 = 8
 *
 * Therefore:
 *
 *     Work at EACH level = O(n)
 *
 * And because there are O(log n) levels:
 *
 *     Total time = O(n) × O(log n)
 *                = O(n log n)
 *
 *
 * ================================================================
 * mix.length
 * ================================================================
 *
 * end is INCLUSIVE.
 *
 * Therefore the number of elements from start to end is:
 *
 *     end - start + 1
 *
 * Example:
 *
 *     start = 3
 *     end = 4
 *
 *     elements = 4 - 3 + 1
 *              = 2
 *
 *     indexes → 3, 4
 *
 * So:
 *
 *     int[] mix = new int[end - start + 1];
 *
 */