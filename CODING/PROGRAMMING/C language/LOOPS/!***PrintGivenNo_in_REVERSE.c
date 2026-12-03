 //   Method-2 :

    #include<stdio.h>
    int main(){
        int n;
        printf("Enter a number : ");
        scanf("%d",&n);

        int r=0;
    // 987 -> 789 -> 7 -> 70 -> 70+8 -> 78 -> 780 -> 780+9 -> 789
    // Thinking appproach- hum r mein add kr rhe h last digit.

        while(n>0){
            //Tumhe ye bottom wale 3 piece of code line sochne h, surwat m jaise he order m likho no problem, run krke problem dekh k order sahi kr lena
            r=r*10;
            r = r + (n%10);
            n = n/10;
        }
        printf("The reversed number is %d",r);
        return 0;
    }
    

/*
    #include <stdio.h>
    #include<math.h>
    int main() {
    int l, n;
    printf("Enter a number: ");
    scanf("%d", &n);

    l = n; // Save the original value of n

    int count = 0;
    // Count the number of digits
    while (n != 0) {
        n = n / 10; 
        count++;
    }

    int i = count - 1;
    int r, y, z = 0;
    n = l; // Restore the original value of n

    // Reconstruct the number
    while (n != 0) {
        r = n % 10;         // Extract the last digit
        y = pow(10, i) * r; // Place the digit in the correct position
        z = z + y;
        n = n / 10;         // Remove the last digit one by one
        i--;
    }

    printf("The number is %d\n", z);
    return 0;
}
*/