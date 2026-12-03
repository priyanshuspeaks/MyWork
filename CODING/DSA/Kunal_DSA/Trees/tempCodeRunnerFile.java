public class tried {

    static int reverse(int n, int sum){
        if(n/10==0) return n;
        return reverse(n/10, (n%10)*10 + sum);
    }
    public static void main(String[] args) {
        int n = 93845;

        System.out.println(reverse(n,0));
    }
}
