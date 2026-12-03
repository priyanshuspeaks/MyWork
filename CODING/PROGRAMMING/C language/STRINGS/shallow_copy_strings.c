// A shallow copy creates a new pointer that points to the same memory location as the original string. 
// It does not allocate new memory for the copied string.
#include <stdio.h>

int main() {
    char str1[] = "Hello";
    char *str2 = str1; // Shallow copy

    printf("Original: %s\n", str1);
    printf("Copied: %s\n", str2);

    // Modifying str1 also modifies str2
    str1[0] = 'M';
    printf("After modification:\n");
    printf("Original: %s\n", str1);
    printf("Copied: %s\n", str2);

    // str2 does not have its own memory, it just points to str1.
	// •Any modification in str1 affects str2 and vice versa.

    return 0;
}