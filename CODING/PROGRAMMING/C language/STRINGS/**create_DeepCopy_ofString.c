#include <stdio.h>

int main() {
    char str1[] = "This is Priyanshu";

    // size count of str1 :
    int i = 0, size = 0;

    while (str1[i] != '\0') {
        size++;
        i++;
    }
    printf("Size is %d\n", size);

    // Copy content of str1 to str2
    char str2[size + 1];  // +1 to store the null terminator

    for (i = 0; i <= size; i++) {  // Copy including '\0'
        str2[i] = str1[i];
    }

    printf("Copied string: %s\n", str2);

    return 0;
}

// Q - Why is it necessary to copy '\0' as well. Computer will automatically add it na?
// Ans - Good question! No, the computer does not automatically add '\0' when copying a string manually. You must explicitly copy it to ensure the new string is properly null-terminated. Let’s break it down:
// Why is '\0' Necessary?
// In C, strings are null-terminated character arrays, meaning they must end with a '\0' to be recognized as valid strings.