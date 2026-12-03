#include<stdio.h>
#include<stdlib.h>

struct node{
    int block;
    struct node *next;
};

int main(){
    struct node *head = NULL, *temp=NULL, *newnode;
    int n,i;
    printf("Enter number of blocks: ");
    scanf("%d",&n);

    for(i=0; i<n; i++){
        newnode = (struct node*)malloc(sizeof(struct node));
        printf("Enter block number: ");
        scanf("%d", &newnode->block);
        newnode->next = NULL;

        if(head==NULL){
            head = temp = newnode;
        }else{
            temp->next = newnode;
            temp = newnode;
        }
    }

    printf("\nFile blocks are:\n");
    temp = head;
    while(temp!=NULL){
        printf("Block %d->", temp->block);
        temp = temp->next;
    }
    printf("NULL\n");

    return 0;
}
