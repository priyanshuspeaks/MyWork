package Concepts;

public class preDecrementVS_postDecrement {
    public static void main(String[] args) {
        PreDec(5);
        // PostDec(5);  // ⭐️⭐️ Stack Overflow bcoz PostDec will dec the only after it finish that particular. Since call is in recursion it will not be decremented until all recusrion call happen.
    }

    static void PreDec(int n){  // 5,4,3,2,1
        if(n==0) return;
        System.out.println(n);   
        PreDec(--n);  // subtract the value first then pass n.
    }

    static void PostDec(int n){  // 5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,.........
        if(n==0) return;
        System.out.println(n);   
        PostDec(n--);   // First pass the value (after calls finished than only can decrease)
    }
}
