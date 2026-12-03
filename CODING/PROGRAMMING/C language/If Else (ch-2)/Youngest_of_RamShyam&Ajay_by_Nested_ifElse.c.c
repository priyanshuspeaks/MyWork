#include<stdio.h>
int main(){
    int a,b,c,d;
    printf("Enter Ram age : ");
    scanf("%d",&a);
    printf("Enter Shyam age : ");
    scanf("%d",&b);
    printf("Enter : Ajay age : ");
    scanf("%d",&c);
    
    if(a<b){
        if(a<c){
            printf("Ram is the Youngest");
        }
        else{ // mtlb c<a
            printf("Ajay is the Youngest");
        }
    }
    else{ // a is already out bcoz in above "if condn" a<b is wrong mtlb b<c is correct mtlb b is small
        if(c<b){
            printf("Ajay is the Youngest");
        }
        else{
            printf("Shyam is the Youngest ");
        }
    }
    return 0;
}