public class tried {

    static int reverseNo(int n, int sum){
        if(n==0){
            return sum;
        }
        return reverseNo(n/10, (n%10) + sum*10);
 
    }
    public static void main(String[] args) {
        int n = 93845;

        System.out.println(reverseNo(n,0));
        
    }
}
