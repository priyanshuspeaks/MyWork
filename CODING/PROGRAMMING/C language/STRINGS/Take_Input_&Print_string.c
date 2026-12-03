#include<stdio.h>

int main(){
    char str[50];

// Method #1 to take input and print string : 
    char Arr[] = " I am the best"; // input
     int i=0;
    while(Arr[i] != '\0'){ // print
        printf("%c",Arr[i]);
        i++;
    }
    printf("\n");

// Method #2 to take input and print string :
    scanf("%99[^\n]",str); // input
    // **NOTE : when u use this always use getchar(); as well
    // **NOTE : if you use scanf("%s",str); than this will only take input of first word as u type space or new line it ended.
    printf("%s",str); // print
    
    printf("\n");

// Method #2 to take input and print string :
    fgets(str, sizeof(str), stdin); // input, here just paste the same : sizeof(str), stdin every time when you use fgets()
    puts(str); // print
    return 0;
}