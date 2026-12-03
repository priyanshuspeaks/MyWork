package Easy;

public class c1_Nto1_and_1toN {
    public static void main(String[] args) {
        printBoth(5);
    }

    static void printBoth(int n){
        if (n == 0) {
            return;
        }
        System.out.println(n); // n to 1  // during funcn calling (pre-recursive)
        printBoth(n - 1);
        System.out.println(n); // 1 to n  // during funcn callout (post-recursive)S
    }
}


