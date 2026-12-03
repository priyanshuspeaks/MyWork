package Easy;

public class c6_PalindromeNum {
    public static void main(String[] args) {
        int n = 10201;
        int digit = (int)(Math.log10(n)) + 1;
        
        // System.out.println(palindrome(n,digit));
        System.out.println(n == reverse(n, digit));
    }

    static int reverse(int n, int digit){
        if(n%10==n) return n;
        return n%10 * (int)Math.pow(10,digit-1) + reverse(n/10, digit-1);
    }

    // static boolean palindrome(int n, int digit){
    //     return n == reverse(n, digit);
    // }
}
