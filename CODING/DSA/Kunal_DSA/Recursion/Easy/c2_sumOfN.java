package Easy;

public class c2_sumOfN {
    public static void main(String[] args) {
        System.out.println(Nsum(25));
    }
    
    static int Nsum(int n){
        if(n==1) return 1;
        return n + Nsum(n-1);
    }
}
