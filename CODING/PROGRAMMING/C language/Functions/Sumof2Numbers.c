

#include<stdio.h>
int add(int a, int b){ // wo a & b ke value yha aake int a & int b m k dabbe m store ho jayenge.
    return a+b;
}
int main(){
    int a;
    int b;
    // ** NOTE : int a & int b dono  bilkul alag alag hote h jo main() & external function m hote h. Dono function m agar a&b  hai to dono m koi relation nhi h.
    printf("Enter the value of a : ");
    scanf("%d",&a);
    printf("Enter the value of b : ");
    scanf("%d",&b);
    int sum = add(a,b); //  NOTE : It means yha a & b ke value ko pass krta hu (na ke a & b ko , only usske value ko) add function m.(Where a & b are known as Formal Parameters and value of a & b is known as Actual Parameters) . (And the process of passing this value of a & b is known as Pass by Value)
    printf("%d",sum);
    return 0;
}