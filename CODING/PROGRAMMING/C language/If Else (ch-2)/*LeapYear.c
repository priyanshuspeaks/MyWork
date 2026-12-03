//to identify whether given year is leap or not

#include<stdio.h>
int main(){
    int n;
    printf("Enter a Year");
    scanf("%d",&n);

    if(n%4==0){
        if(n%100==0){ // n % 100 == 0 is used to check if a year is a century year (like 1900, 2000, etc.).	Century years need an extra check (n % 400 == 0) to be considered leap years.
            if(n%400==0){
                printf("Yes %d is a leap year",n);
            }
            else{
                printf("No, %d is not a leap year",n);
            }
        }
        else{
            printf("Yes %d is a leap year",n);
        }
    }
    else{
        printf("No, %d is not a leap year",n);
    }

    // Method #2:
    // if ((n % 4 == 0 && n % 100 != 0) || (n % 400 == 0))
    //     printf("Yes, %d is a leap year\n", n);
    // else
    //     printf("No, %d is not a leap year\n", n);

    return 0;
}