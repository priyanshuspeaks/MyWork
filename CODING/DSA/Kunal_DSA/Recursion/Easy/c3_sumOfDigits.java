package Easy;

public class c3_sumOfDigits {
    public static void main(String[] args) {
        System.out.println(digitSum(1234));
    }

    static int digitSum(int n){
        // if(n==0) return 0;
        // if(n%10==n) return n;
        if(n/10==0) return n;
        
        return n%10 + digitSum(n/10);
    }
}
