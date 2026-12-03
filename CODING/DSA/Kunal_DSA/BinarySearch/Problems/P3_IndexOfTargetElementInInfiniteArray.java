package DSA.Kunal_DSA.BinarySearch.Problems;

public class P3_IndexOfTargetElementInInfiniteArray {

    static int ans(int[] arr, int target){
        // starting interval ka s -> arr[0] and e -> arr[1]
        int s = 0; 
        int e = 1;

        // Interval tb tk aage double krke badhata rhunga jb tk target interval m lie nhi krta.
        // To target lie in interval target<e and until target > e double the interval size

        while(target>arr[e]){
            int temp = s;
            s = e + 1;
            e = e + (e - temp + 1)*2;
        }

        return bs(arr, target, s, e);
    }

    static int bs(int[] arr, int target, int s, int e){
        while(s<=e){
            int m = s+(e-s)/2;
            if(target>arr[m]) s = m+1;
            else if(target<arr[m]) e = m-1;
            else return m;
        }
        return -1;
    }
    public static void main(String[] args) {

        // A very large array can be called as infinite array :
        int[] arr = {1,23,45,54,64,76,87,99,101,324,455,565,577,676,786,876,897,899,978,5644,56657,857656};
        int target = 101;

        System.out.println(ans(arr, target));
    }
}
