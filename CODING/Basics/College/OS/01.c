#include<stdio.h>

int main(){
    int start, length, i;

    printf("Enter starting block: ");
    scanf("%d",&start);

    printf("Enter number of blocks: ");
    scanf("%d",&length);

    printf("\nFile allocated at block:\n");

    for(i=start; i<start+length; i++){
        printf("Block %d\n",i);
    }

    return 0;

}