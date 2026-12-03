package Strings.SubsetsProblem;

public class c5_PermutationCounter {

    public static void main(String[] args) {
        String unprocessed = "abc";
        
        System.out.println("Execution Trace Started...");
        int totalPermutations = permutationCount("", unprocessed);
        
        System.out.println("Total Permutations for '" + unprocessed + "': " + totalPermutations);
        // Formula: N characters -> N! permutations (e.g. 3! = 3 * 2 * 1 = 6)
    }

    /*
     * p  -> Processed string (jo string abhi tak build hui hai)
     * up -> Unprocessed string (remaining characters)
     */
    public static int permutationCount(String p, String up) {
        
        // BASE CASE: Jab unprocessed string khali ho jaye, matlab 1 full permutation ban gayi hai
        if (up.isEmpty()) {
            return 1; 
        }

        int count = 0; // Local counter to accumulate permutations from all branches
        char ch = up.charAt(0); // Pehla character jo insert karna hai

        // Loop to insert 'ch' into every possible position of 'p'
        for (int i = 0; i <= p.length(); i++) {
            
            String first = p.substring(0, i);           // 'p' ka prefix part (0 se i tak)
            String second = p.substring(i, p.length()); // 'p' ka suffix part (i se end tak)
            
            // Sub-branch recursive call karke returning count ko 'count' variable me add kar rahe hain
            count = count + permutationCount(first + ch + second, up.substring(1));
        }

        // Loop khatam hone par saari sub-branches ka total count parent node ko return kar do
        return count;
    }
}
