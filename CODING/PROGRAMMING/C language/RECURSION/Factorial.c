// Recursion ka mtlb he kya hota h ke aapne aap ko call krna taki aapne se choote problem ko solve kr lu aur wo mujhe ans lake de dega

#include<stdio.h>

int factorial(int n){ // for eg: if n=5 than function factorial(5) nikalega than pta chlega that is 5*4! than function 4! nikalne k liye wapas factorial(4) k liye call lagayega than pta chlega that 4*3! than 3! nikalne k liye again call lgega it goes on till 2! that is 2*1! but now n==1 hai to to call to hoga function but wo calculate hone se phyle if condition aa jayega jo ke return kr dega 1 ,since return aya so function wo wala whi end ho jayeag and now back track hoga,1! ke value 2! m jayegi than 2! calculate hoke wo 3! m jayege than 4! and at last 5!=5*4! and finally value calculate ho jayegi. 
    if(n==1 || n==0) return 1; // known as BASE CASE. use to stop function calling in recursion.
    int recAns = n*factorial(n-1);
    return recAns;
}

int main(){
    int n;
    printf("Enter a number : ");
    scanf("%d",&n);
    int fact = factorial(n);
    printf("%d",fact);
    return 0;
}