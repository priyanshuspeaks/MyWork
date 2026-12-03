package DSA.Kunal_DSA.Heap_HashmapAndHashtable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ============================================================================
 * ESSENTIAL HASHMAP METHODS FOR DSA
 * ============================================================================
 * In 95% of DSA problems, you only need:
 *   1. put(key, val)           -> O(1) avg: Insert or update
 *   2. get(key)                -> O(1) avg: Retrieve value (returns null if missing)
 *   3. getOrDefault(key, def)  -> O(1) avg: Safe retrieval (frequency counting)
 *   4. containsKey(key)        -> O(1) avg: Existence check
 *   5. remove(key)             -> O(1) avg: Delete pair
 *   6. entrySet() / keySet()   -> O(N): Traversal
 * ============================================================================
 */
public class Hashmap {
    public static void main(String[] args) {

        // ========================================================
        // 1. THE 5 CORE METHODS
        // ========================================================
        HashMap<String, Integer> map = new HashMap<>();

        // 1. put(key, value) -> Inserts new pair OR updates existing value
        map.put("Kunal", 90);
        map.put("Priyanshu", 98);
        map.put("Rahul", 85);
        map.put("Rahul", 92); // Overwrites 85 with 92

        // 2. get(key) -> Returns value, or NULL if key does not exist
        System.out.println("Get Kunal: " + map.get("Kunal"));     // 90
        System.out.println("Get Unknown: " + map.get("Unknown")); // null

        // 3. getOrDefault(key, defaultValue) -> THE #1 METHOD FOR DSA
        // Returns value if key exists; returns defaultValue (e.g. 0) if missing
        System.out.println("Kunal score: " + map.getOrDefault("Kunal", 0));     // 90
        System.out.println("Unknown score: " + map.getOrDefault("Unknown", 0)); // 0 (no null pointer!)

        // 4. containsKey(key) -> O(1) check if key exists
        System.out.println("Has Priyanshu? " + map.containsKey("Priyanshu")); // true
        System.out.println("Has Suresh? " + map.containsKey("Suresh"));       // false

        // 5. remove(key) -> Deletes key-value pair
        map.remove("Rahul");
        System.out.println("Has Rahul after remove? " + map.containsKey("Rahul")); // false

        // size() & isEmpty()
        System.out.println("Map size: " + map.size()); // 2

        // 6. putIfAbsent(key, value) -> Inserts ONLY if key is not already present (or mapped to null)
        map.putIfAbsent("Kunal", 50);   // "Kunal" already exists (90), so it does NOT overwrite
        map.putIfAbsent("Aman", 88);    // "Aman" is missing, so it inserts ("Aman" -> 88)
        System.out.println("Kunal after putIfAbsent: " + map.get("Kunal")); // 90
        System.out.println("Aman after putIfAbsent: " + map.get("Aman"));   // 88


        // ========================================================
        // 2. HOW TO ITERATE IN DSA
        // ========================================================
        System.out.println("\n--- Iteration ---");

        // Way A: entrySet() -> Best when you need BOTH key & value
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // Way B: keySet() -> When you only need the keys
        for (String key : map.keySet()) {
            System.out.println("Key: " + key);
        }


        // ========================================================
        // 3. TOP 3 DSA IMPLEMENTATIONS & IDIOMS
        // ========================================================
        System.out.println("\n--- Top DSA Implementations ---");

        // Idiom A: Frequency Counter (Array / String problems)
        String[] words = {"apple", "banana", "apple", "orange", "banana", "apple"};
        HashMap<String, Integer> freqMap = new HashMap<>();
        for (String w : words) {
            freqMap.put(w, freqMap.getOrDefault(w, 0) + 1);
        }
        System.out.println("Frequency Map: " + freqMap); // {banana=2, orange=1, apple=3}

        // Idiom B: Two Sum Complement Check (LeetCode 1)
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        HashMap<Integer, Integer> numToIndex = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (numToIndex.containsKey(complement)) {
                System.out.println("Two Sum indices: [" + numToIndex.get(complement) + ", " + i + "]");
                break;
            }
            numToIndex.put(nums[i], i);
        }

        // Idiom C: Graph Adjacency List (Graph BFS/DFS problems)
        Map<Integer, List<Integer>> adjList = new HashMap<>();
        // Add edge from 1 -> 2
        if (!adjList.containsKey(1)) {
            adjList.put(1, new ArrayList<>());
        }
        adjList.get(1).add(2);
        adjList.get(1).add(3);
        System.out.println("Graph Adjacency List: " + adjList); // {1=[2, 3]}
    }
}