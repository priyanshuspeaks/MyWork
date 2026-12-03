#include<stdio.h>
int main(){
    char str[100];

    puts("Enter a string");
    scanf("%99[^\n]s",str);
    getchar(); // to eat the extra '\n'

    int count = 0; 
    int i=0;
    while(str[i] != '\0'){  // we have to use extra 2nd condition bcoz new line k count ko hatane k liye - If i dont use that condn than You’re getting a size one greater than expected because fgets() reads the newline character (\n) when you press Enter. fgets reads the input and stores it in str, including the newline character if there’s space available.You’re counting everything in str, including the newline (\n) and the null terminator (\0).Since fgets() includes \n before \0, the count ends up being one greater than the expected length of the visible string.
        count++;
        i++;
    }

    for(int i=0,j=count-1; i<=j; i++,j--){
        char temp = str[i];
        str[i] = str[j];
        str[j] = temp;
    }
    puts("The reverse sytring is : ");
    puts(str);

    // printf("\ncount is %d",count);
    
    return 0;
}