package DSA.Kunal_DSA.BinarySearch.Problems;

public class P5_RotatedSortedArray_LC33 {

    // Solution method placed inside the same public class
    public int search(int[] nums, int target) {
        int s = 0;
        int e = nums.length - 1;
        
        while (s <= e) {
            int m = s + (e - s) / 2;
            
            // 1. Found the target!
            if (nums[m] == target) {
                return m;
            }
            
            // 2. Check if the LEFT half is normally sorted
            if (nums[s] <= nums[m]) {
                // Is the target trapped inside this sorted left half?
                if (target >= nums[s] && target < nums[m]) {
                    e = m - 1; // Search left
                } else {
                    s = m + 1; // Search right
                }
            } 
            // 3. Otherwise, the RIGHT half must be normally sorted
            else {
                // Is the target trapped inside this sorted right half?
                if (target > nums[m] && target <= nums[e]) {
                    s = m + 1; // Search right
                } else {
                    e = m - 1; // Search left
                }
            }
        }
        
        return -1; // Target not found
    }

    // Main method to run and test your code directly
    public static void main(String[] args) {
        // Instantiate the class to call the search method
        P4_RotatedSortedArray_LC33 solver = new P4_RotatedSortedArray_LC33();
        
        // Test Case: Look for 0 in the rotated array
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;
        
        int result = solver.search(nums, target);
        
        System.out.println("Array: [4, 5, 6, 7, 0, 1, 2]");
        System.out.println("Searching for target: " + target);
        System.out.println("Found at Index: " + result); // Expected Output: 4
    }
}

