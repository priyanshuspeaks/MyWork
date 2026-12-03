//to identify and print given niumber is Even or Odd

#include<stdio.h>
int main(){
    int n;  // dabba bna jisme ke ek integer store krna h
    printf("Enter a number");
    scanf("%d",&n);  // bana hua dabbe m user ne ek input integer dala
    if(n%2==0){     //if ka baad jo bracket lga h uss bracket m jo h usko condition bolte h to agar wo condition true hoga to printf chlega aur output print hoga, agar condition false then wo code whi stop ho jayega (mtlb printf nhi chlega if ka aage wala) aur next line execute hoga
         printf("Even Number"); 
    }
    else{
        printf("Odd Number");
    }
    /*if(n%2!=0){
        printf("Odd Number");
    }*/
    return 0;
}