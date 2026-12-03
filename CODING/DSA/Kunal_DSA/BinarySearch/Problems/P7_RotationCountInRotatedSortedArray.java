public class P7_RotationCountInRotatedSortedArray {

    static int funcn(int arr[]){
        int s = 0;
        int e = arr.length-1;

        if(arr[s]<arr[e]) return 0;

        while(s<e){
            int m = s + (e-s)/2;
            if(arr[m]>arr[m+1]) return m+1;
            else if(arr[m]<arr[m-1]) return m;
            else if(arr[s]>arr[m]) e = m-1;
            else if(arr[s]<arr[m]) s = m+1;
        }
        return 0;
    }
    
    public static void main(String[] args) {
        int[] arr = {15,18,2,3,6,12};
        int[] brr = {1,2,3,4,5,6,7};
        // k = ??

        System.out.println(funcn(arr));
         System.out.println(funcn(brr));

    }
}


 