// Space time complexity means having space complexity and time complexity
// means code should be time efficient and space (storage) efficient

//What is Time Complexity?
//Time complexity measures the amount of time an algorithm takes to run as a function of input size  n . It helps analyze the efficiency of an algorithm, particularly for large inputs.
// Time complexity is expressed using Big-O notation (e.g.,  O(n) ,  O(n^2) ,  O(\log n) ). This notation describes the upper bound of an algorithm’s growth rate, ignoring constant factors and lower-order terms.
// For eg:
// If an algorithm has a time complexity of  O(k * n) , where  k  is a constant, it simplifies to  O(n) .
// 	If  k  is a constant, then  O(k + n) = O(n)  because we ignore constant terms in Big-O notation
// For  n \times n , the time complexity is: O(n * n) = O(n^2)
// For  (n-1) \times n , the time complexity is: O((n - 1) \times n) = O(n^2)
// bcoz : In Big-O notation, we ignore lower-order terms (like  -n ) and constant coefficients. Conclusion: The subtraction of 1 has no asymptotic impact, so  (n-1) \times n  simplifies to  O(n^2) .
// Eg O(3n^3 + 2n^2 + 8n) => n^3
// eg O(n^1/2 + 8) => n^1/2
// eg O(n^3/2 + n +1) => n^3/2

// Space complexity:
// Space Complexity: O(1) for Constant space bcoz : It only uses a few integer variables.There is no recursion, so there is no extra space used for function calls.It runs in-place and modifies the inputs.
// Space Complexity: O(log(min(n, m))) for (recursion stack). The recursive approach is more elegant but uses extra space due to recursion stack calls.

    #include<stdio.h>
    int main(){
        int target;
        int arr[8] = {3,7,9,4,1,2,19,16};
        printf("Enter the target element : ");
        scanf("%d",&target);
        for(int i=0; i<8; i++){
            for(int j=i; j<8; j++){
                if(arr[i] + arr[j] == target){
                    printf("\n");
                    printf("Two numbers whose sum is the target element are :");
                    printf("%d ",arr[i]);
                    printf("%d",arr[j]);
                }
            }
            
        }
        return 0;
    }
