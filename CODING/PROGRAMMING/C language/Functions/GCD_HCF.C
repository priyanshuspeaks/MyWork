#include <stdio.h>

// Function to compute GCD using the Euclidean Algorithm
int gcd(int a, int b) {
    while (b != 0) {  
        int temp = b;
        b = a % b;  // Update b with remainder
        a = temp;   // Swap a with old b
    }
    return a;
}

int main() {
    int n, m;

    // Taking input
    printf("Enter 1st number : ");
    scanf("%d", &n);
    printf("Enter 2nd number : ");
    scanf("%d", &m);

    // Compute GCD using the Euclidean Algorithm
    int result = gcd(n, m);

    // Print the result
    printf("GCD is : %d\n", result);

    return 0;
}