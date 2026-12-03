public class demo2 {
    public static void main(String[] args) {
        
        int n = 1;
        byte b = 1;

        byte store_byte = (byte)(n<<7);
        int store_int = (n<<7);
        System.out.println(store_byte);
        System.out.println(store_int);


        int c = 5;
        int d = 10;
        int e = 15;

        boolean store = (c<d) & (c<e);
        System.out.println(store);


    }
}
