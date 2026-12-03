package DSA.Kunal_DSA.Heap_HashmapAndHashtable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/**
 * ============================================================================
 * ESSENTIAL HASHSET METHODS FOR DSA
 * ============================================================================
 * In 95% of DSA problems, you only need 4 methods:
 *   1. add(x)       -> O(1) avg
 *   2. contains(x)  -> O(1) avg
 *   3. remove(x)    -> O(1) avg
 *   4. size()       -> O(1)
 * ============================================================================
 */
public class Hashset {
    public static void main(String[] args) {

        // ========================================================
        // 1. THE ONLY 4 METHODS YOU REALLY NEED IN DSA
        // ========================================================
        HashSet<Integer> set = new HashSet<>();

        // 1. add(e) -> Inserts element.
        // Returns TRUE if added, FALSE if it was already present (duplicate).
        set.add(10);
        set.add(20);
        set.add(30);
        boolean wasAdded = set.add(10); // false (already exists!)
        System.out.println("Was duplicate 10 added? " + wasAdded); // false

        // 2. contains(e) -> O(1) Membership test.
        // Used in: Two Sum, visited node checks, cycle detection.
        System.out.println("Contains 20? " + set.contains(20)); // true
        System.out.println("Contains 50? " + set.contains(50)); // false

        // 3. remove(e) -> O(1) Removal.
        // Used in: Sliding window eviction, Backtracking un-mark.
        set.remove(20);
        System.out.println("Contains 20 after removal? " + set.contains(20)); // false

        // 4. size() & isEmpty()
        System.out.println("Unique count (size): " + set.size()); // 2
        System.out.println("Is empty? " + set.isEmpty()); // false


        // ========================================================
        // 2. ITERATION & CONVERTING TO LIST (For LeetCode Return Types)
        // ========================================================
        System.out.println("\n--- Iteration & Conversion ---");

        // Traversing unique elements:
        for (int num : set) {
            System.out.println("Element: " + num);
        }

        // When a LeetCode problem asks you to return a List<Integer> of unique items:
        List<Integer> list = new ArrayList<>(set);
        System.out.println("Converted to List: " + list);


        // ========================================================
        // 3. TOP 3 REAL DSA PATTERNS
        // ========================================================
        System.out.println("\n--- Top DSA Patterns ---");

        // Pattern A: Instant Duplicate Check (LeetCode 217)
        // set.add() returns false if the item was already seen!
        int[] nums = {1, 2, 3, 4, 2};
        HashSet<Integer> seen = new HashSet<>();
        for (int n : nums) {
            if (!seen.add(n)) {
                System.out.println("Found duplicate: " + n);
                break;
            }
        }

        // Pattern B: Longest Consecutive Sequence (LeetCode 128 - O(N))
        // Trick: Only start a streak if (num - 1) is NOT in the set!
        int[] arr = {100, 4, 200, 1, 3, 2};
        HashSet<Integer> numSet = new HashSet<>();
        for (int x : arr) numSet.add(x);

        int maxStreak = 0;
        for (int x : numSet) {
            if (!numSet.contains(x - 1)) { // x is the start of a sequence
                int curr = x;
                int streak = 1;
                while (numSet.contains(curr + 1)) {
                    curr++;
                    streak++;
                }
                maxStreak = Math.max(maxStreak, streak);
            }
        }
        System.out.println("Longest consecutive sequence length: " + maxStreak); // 4 (1, 2, 3, 4)

        // Pattern C: Sliding Window Eviction (LeetCode 3)
        // Evict from set when a duplicate character enters the window
        String s = "abcabcbb";
        HashSet<Character> window = new HashSet<>();
        int left = 0, maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            while (window.contains(s.charAt(right))) {
                window.remove(s.charAt(left)); // shrink from left
                left++;
            }
            window.add(s.charAt(right));
            maxLen = Math.max(maxLen, right - left + 1);
        }
        System.out.println("Longest substring without repeating characters: " + maxLen); // 3
    }
}
