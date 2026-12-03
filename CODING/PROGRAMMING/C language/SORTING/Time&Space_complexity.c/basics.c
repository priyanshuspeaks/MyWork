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

// what is Sorting?
// Sorting is the process of arranging elements in a specific order. It is a fundamental operation in computer science and is used in various applications, such as searching, data analysis, and more. There are many sorting algorithms, each with its own advantages and disadvantages. Some common sorting algorithms include bubble sort, selection sort, insertion sort, merge sort, quick sort, and heap sort.
// sorting m elements ko arrange karna in increasing or decreasing order is called sorting.
// normally sorting likha h to increasing order me hota h.
// agar decreasing sorting h to means arrange in decreasing order.



    
