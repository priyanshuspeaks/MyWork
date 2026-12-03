package DSA.Kunal_DSA.BinarySearch;

public class binarySearch {

    static int bs(int[] arr, int target){
        int s = 0;
        int e = arr.length-1;
        // if(s>e) return -1;

        while(s<=e){
            // Not using (s+e)/2 bcoz if s and e are too big then on adding them int may get overflow
            int m = s + (e - s) / 2;

            if(target>arr[m]) s = m+1;
            else if(target<arr[m]) e = m-1;
            else return m;
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {0,2,4,6,9,11,12,14,20,36,48};
        int target = 11;
        if(bs(arr, target)!=-1) System.out.println("Element found at the index " + bs(arr, target));
        else System.out.println("Element not found");
    }

    // P1_searchIn2DRowColumnWiseSortedMatrix
}
