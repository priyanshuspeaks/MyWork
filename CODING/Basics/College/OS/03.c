#include<stdio.h>

int main(){
    int indexBlock, n, i;
    int blocks[50];

    printf("Enter index block number: ");
    scanf("%d",&indexBlock);

    printf("Enter number of blocks: ");
    scanf("%d",&n);

    printf("Enter block number:\n");
    for(i=0; i<n; i++){
        for(i=0; i<n; i++){
            scanf("%d",&blocks[i]);
        }

        printf("\nIndex Block: %d\n", indexBlock);
        printf("File blocks are:\n");

        for(i=0; i<n; i++){
            printf("Block %d\n",blocks[i]);
        }

        return 0;

    }
}