// A deep copy allocates new memory and copies the actual string content into it, making them independent.(changes in one does not affect the other)
// means any modification in str1 does not affects str2 and vice versa.

#include<stdio.h>
int main(){
    char str1[] = "physics wallah";
    char str2[] = "college wallah"; // str2 has its own separate memory.

    // Modifying one string :
    str1[0] = 'M';
    printf("%s\n",str1);
    printf("%s\n",str2);

    return 0;
}

// **Imp. NOTE :
// When to Use Which?
	// •	Use shallow copy when you want to share data between multiple variables without extra memory allocation.
	// •	Use deep copy when you need an independent copy of the string to avoid unintended modifications.