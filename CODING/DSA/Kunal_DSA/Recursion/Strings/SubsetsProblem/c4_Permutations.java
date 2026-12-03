package Strings.SubsetsProblem;

import java.util.ArrayList;

/**
 * ======================================================================================
 * MASTER SNIPPET: STRING PERMUTATIONS & THE "3-PART ADDITION"
 * ======================================================================================
 * 
 * FIRST PRINCIPLES: THE SUBSTRING MECHANIC
 * To generate permutations, we must take the current character (`ch`) and insert it 
 * at EVERY possible index inside the processed string (`p`).
 * 
 * Rule of Permutation Slots: A string of length L has exactly L + 1 insertion slots.
 * If processed string `p` = "ab" (length 2), we can insert 'c' at index 0, 1, or 2.
 * 
 * The Loop Execution (Inserting 'c' into "ab"):
 *   i = 0: "" + 'c' + "ab"   => "cab"
 *   i = 1: "a" + 'c' + "b"   => "acb"
 *   i = 2: "ab" + 'c' + ""   => "abc"
 * 
 * ======================================================================================
 * MENTAL MODEL & ASCII RECURSION VISUALIZATION
 * ======================================================================================
 * 
 *                     permutations(p="", up="abc")
 *                               |  
 *                         (Extract ch = 'a')
 *                               |
 *                     permutations(p="a", up="bc")
 *                  /                          \ 
 *          (Extract ch = 'b')           (Extract ch = 'b')
 *         /                            \
 *  permutations("ba", "c")            permutations("ab", "c")
 *     /       |       \                  /       |       \ 
 * (ch='c') (ch='c') (ch='c')         (ch='c') (ch='c') (ch='c')
 *   /         |         \              /         |         \
 * "cba"     "bca"      "bac"        "cab"      "acb"      "abc"
 * 
 * ======================================================================================
 * UNDER-THE-HOOD MECHANICS: JVM, HEAP, AND COMPLEXITY
 * ======================================================================================
 * 1. String Immutability & Heap Allocation:
 *    Java Strings are completely immutable. When the code executes `first + ch + second`, 
 *    the JVM does NOT inject `ch` into an existing memory block. 
 *    - In Java 8 and older: It compiles to `new StringBuilder(first).append(ch).append(second).toString();`
 *    - In Java 9+: It uses `StringConcatFactory` with `invokedynamic`.
 *    Result: Every single branch creates a brand-new String object on the Heap.
 * 
 * 2. Time Complexity: O(N * N!)
 *    There are N! permutations mathematically. For each permutation, string concatenation 
 *    takes O(N) time because characters must be copied to a new character array.
 * 
 * 3. Space Complexity: O(N)
 *    Even though we generate N! permutations, the maximum depth of the Recursion Call Stack 
 *    at any given exact millisecond is N (the length of the string).
 * 
 * ======================================================================================
 */

public class c4_Permutations {
    public static void main(String[] args) {
        System.out.println("Execution Trace Started...");
        permutations("", "abc");

        System.out.println("\nPermutations List:");
        ArrayList<String> ans = permutationsList("", "abc");
        System.out.println(ans);
    }

    /*
     * p  -> Processed string (jo string abhi tak ban chuki hai)
     * up -> Unprocessed string (jo characters abhi bache hain)
     */
    public static void permutations(String p, String up) {
        
        // BASE CASE: Jab unprocessed string khali ho jaye, matlab full permutation ban gayi hai
        if (up.isEmpty()) {
            System.out.println(p);
            return; 
        }

        // STEP 1: Unprocessed string ka pehla character (ch) nikalo
        char ch = up.charAt(0); 

        // STEP 2: 'ch' ko 'p' ke har position/slot (0 se len tak) me insert karne ke liye loop chalao
        for (int i = 0; i <= p.length(); i++) {
            
            // Part 1: 'p' ka pehla hissa (index 0 se i tak)
            String first = p.substring(0, i);
            
            // Part 2: 'p' ka bacha hua hissa (index i se end tak)
            String second = p.substring(i, p.length());
            
            // STEP 3: Teeno parts combine karo (first + ch + second) aur 
            // unprocessed me se pehla char hata kar (up.substring(1)) next recursion call karo
            permutations(first + ch + second, up.substring(1));
        }
    }

    // M#2:
    // Function to return all permutations as an ArrayList<String>
    static ArrayList<String> permutationsList(String p, String up) {
        // BASE CASE: Jab unprocessed empty ho jaye, ek local list bana ke 'p' add karo aur return kar do
        if (up.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        // Extract first character of unprocessed string
        char ch = up.charAt(0);

        // Local list for storing results of current function call & its child calls
        ArrayList<String> ans = new ArrayList<>();

        for (int i = 0; i <= p.length(); i++) {
            String f = p.substring(0, i); // prefix part
            String s = p.substring(i, p.length()); // suffix part

            // Recursive calls se jo list return hogi, uske saare elements ko 'ans' list me add kar do
            ans.addAll(permutationsList(f + ch + s, up.substring(1)));
        }

        return ans;
    }
}


