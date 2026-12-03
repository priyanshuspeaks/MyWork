public class FiboNo {
    public static void main(String[] args) {
        int n = 8;
        
        System.out.println(fibo(n));
    }

    static int fibo(int n){
        if(n==0 || n==1){
            return n;
        }
        return fibo(n-2) + fibo(n-1);
    }
}
