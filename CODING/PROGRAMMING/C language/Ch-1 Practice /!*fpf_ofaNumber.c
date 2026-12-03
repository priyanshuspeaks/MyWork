
#include<stdio.h>
int main(){
    float x;
    printf("Enter the number : ");
    scanf("%f",&x);
    float f;
    int i;
    i = x/1; // I have done this step bcoz to get fp i need to subtract x ka integral part from x. so esse m integer bna skta hu bcoz int/int =int always
    f = x - i;
    printf("The fractional part of entered number is : %f",f);
    return 0;
} 

    /* M#2 - Chat GPT code :
    #include<stdio.h>
int main() {
    float x;    // Declare 'x' as a float
    printf("Enter the number: ");
    scanf("%f", &x);

    int i;      // To store the integer part
    float f;    // To store the fractional part

    i = (int)x; // Extract the integer part
    f = x - i;  // Subtract to get the fractional part

    printf("The fractional part of the entered number is: %f\n", f);
    return 0;
}   */
    

/*#include<stdio.h>
int main() {
    float x;
    printf("Enter the number");
    scanf("%f",&x);
    int y;
    y = x;
    float z = x - y;
    printf("The fractional part of entered number is : %f",z);
    return 0;
} */