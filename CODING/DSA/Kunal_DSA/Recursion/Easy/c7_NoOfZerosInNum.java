
// Imp. ⭐️⭐️⭐️
// Solve lc 1342 after that.

package Easy;

public class c7_NoOfZerosInNum {
    public static void main(String[] args) {
        System.out.println(zeros(104020,0));
    }

    static int zeros(int n, int count){
        if(n==0) return count; // base condn

        if(n%10==0) return zeros(n/10,count+1);
        else return zeros(n/10, count);
    }
}

// To understand why every call returns 3 after hitting base condition : 

// key visualisation - whatever value is returned from base conditon will be further returned 
// by every function call.

// Step 1: zeros(0, 3) reaches the base case:
//         if (n == 0) return count;  // count is 3!
//         It hands '3' to the caller below it.

// Step 2: zeros(1, 3) was waiting at line 11:
//         return zeros(0, 3);
//         Since zeros(0, 3) evaluated to 3, this becomes:
//         return 3; ────────────┐ (hands 3 to zeros(10, 2))
//                               │
// Step 3: zeros(10, 2) was waiting at line 10:
//         return zeros(1, 3);   │
//         Since zeros(1, 3) gave 3, this becomes:
//         return 3; ────────────┤ (hands 3 to zeros(104, 2))
//                               │
// Step 4: zeros(104, 2) was waiting at line 11:
//         return zeros(10, 2);  │
//         Since zeros(10, 2) gave 3, this becomes:
//         return 3; ────────────┤ (hands 3 to zeros(1040, 1))
//                               │
// Step 5: zeros(1040, 1) was waiting at line 10:
//         return zeros(104, 2); │
//         Since zeros(104, 2) gave 3, this becomes:
//         return 3; ────────────┤ (hands 3 to zeros(10402, 1))
//                               │
// Step 6: zeros(10402, 1) was waiting at line 11:
//         return zeros(1040, 1);│
//         Since zeros(1040, 1) gave 3, this becomes:
//         return 3; ────────────┤ (hands 3 to zeros(104020, 0))
//                               │
// Step 7: zeros(104020, 0) was waiting at line 10:
//         return zeros(10402, 1);
//         Since zeros(10402, 1) gave 3, this becomes:
//         return 3; ────────────┘ (hands 3 to main())

// Step 8: main() finally gets 3 and prints: 3





