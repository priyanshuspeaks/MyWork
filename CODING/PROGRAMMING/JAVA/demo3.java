public class demo3 {
    public static void main(String[] args) {
        int n = 8;
        boolean check = false;
        for(int i=2; i<n; i++){
            if(n%i==0){
                check = true;
            }
        }

        if(check==false) System.out.println("Number is Prime");
        else System.out.println("Number is not Prime");
    }
}
