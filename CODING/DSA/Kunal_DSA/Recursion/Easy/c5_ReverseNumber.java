package Easy;

public class c5_ReverseNumber {
    public static void main(String[] args) {
        int n = 1234;
        
        // Instant digit count using math instead of a loop or a function to find no. of digits of a number.
        int digit = (int)(Math.log10(n)) + 1; 
        
        System.out.println(reverse(n, digit));
        System.out.println(reverse3(n, 0));
    }

    // 👉M#1 : Good soln.

     static int reverse(int n, int digit) {
        if (n % 10 == n) return n;
        return n % 10 * (int)Math.pow(10, digit - 1) + reverse(n / 10, digit - 1);
    }


    // 👉M#2 : ok soln (waste as it can be done by iteration)

    static int sum = 0;
    static void reverse2(int n){
        if(n==0) return;
        sum = sum * 10 + n%10;
        reverse2(n/10);
    }

    // 👉M#3 : Great soln.

    static int reverse3(int n, int rev) {
        // Logic - rem nikalo aur usko add kr do previous result me 10 multiply krke ((rev * 10) + (n % 10)))
        if (n == 0) return rev;
        return reverse3(n / 10, (rev * 10) + (n % 10)); 
    }   

}



// M#3 : Recursion Tree

// reverse(1234, 0)
//    │
//    └──► reverse(123, (0 * 10) + 4)  => reverse(123, 4)
//            │
//            └──► reverse(12, (4 * 10) + 3)  => reverse(12, 43)
//                    │
//                    └──► reverse(1, (43 * 10) + 2)  => reverse(1, 432)
//                            │
//                            └──► reverse(0, (432 * 10) + 1) => reverse(0, 4321)
//                                    │
//                                    └──► [Base Case: n == 0] -> Returns 4321
