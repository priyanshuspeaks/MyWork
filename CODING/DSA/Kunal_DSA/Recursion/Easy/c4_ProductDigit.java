package Easy;

public class c4_ProductDigit {
    public static void main(String[] args) {
        System.out.println(product(257887));
    }

    static int product(int n){
        if(n%10==n) return n;  // ✨if(n==0) return 1   // ✨if(n<=9) return n;
        return n%10 * product(n/10);
    }

}
