// gfg question link
// https://www.geeksforgeeks.org/problems/minimum-steps-to-make-product-equal-to-one/1?page=6&difficulty[]=0&category[]=Arrays&sortBy=submissions

// 👉👉M#1 -By counting & operating with number of negative numbers
#include<iostream>
#include<cmath>
using namespace std;

int main() {
    int n;
    cout << "Enter size of array: ";
    cin >> n;

    int arr[n];
    cout << "Enter elements: ";
    for(int i = 0; i < n; i++) {
        cin >> arr[i];
    }

    int steps = 0; // count steps
    int negativeCount = 0; // count total number of -ve numbers in array
    int zeroCount = 0; // count total number of zero in array
    // ⭐️⭐️ NOTE :
    // Agar number of -ve number odd h && agar array m element zero nhi h to ek -ve nmber ko -1 se +1 bhe pauchana hoga
    // Agar number of -ve number odd h && agar array m element zero h kitne bhe ho to zero usko samhal lega 0 se -1 banke.
    // Agar number of -ve number even h to koi problem he nhi h kuch dekhna he nhi prega.

    for(int i = 0; i < n; i++) {
        if(arr[i] == 0) {   // counting number of zero elements in array(it is going to help after sometime)
            zeroCount++;
        } 
        else if(arr[i] < 0) {  
            // For negative numbers: minimum steps to make it -1
            steps += abs(arr[i]) - 1; 
            negativeCount++;
        } 
        else {  
            // For positive numbers: minimum steps to make it 1
            steps += arr[i] - 1;
        }
    }

    // If the number of negative numbers is odd, the product will be -1
    if(negativeCount % 2 != 0) {
        if(zeroCount > 0) {
            // Use one zero to become -1, remaining zeros to 1
            steps += zeroCount;  
        } else {
            // No zero available to fix odd negatives — need 2 extra steps to flip one -1 to 1
            steps += 2;
        }
    } 
    else {
        // If negatives are even, all zeros can directly convert to 1
        steps += zeroCount;
    }

    cout << "Minimum steps = " << steps << endl;

    return 0;
}


// 👉👉M#2 : By multiply logic

#include<iostream>
using namespace std;

int main() {
    int n;
    cout << "Enter size of array: ";
    cin >> n;

    int arr[n];
    cout << "Enter elements: ";
    for(int i = 0; i < n; i++) {
        cin >> arr[i];
    }

    int count_zero = 0;  // Counts how many zeros are in the array
    int mul = 1;         // Tracks the overall product sign (+1 or -1)
    int steps = 0;       // Total steps needed to make all elements either 1 or -1

    for(int i = 0; i < n; i++) {

        if(arr[i] > 0) {
            // If the number is already positive, reduce it to 1
            // Each step decreases the number by 1 until it reaches 1
            steps += arr[i] - 1;
            // No need to change the sign tracker (multiplying by 1 doesn’t change the product). But if you still want u can write:
            mul *= 1;
        }
        else if(arr[i] < 0) {
            // If the number is negative, convert it to -1
            // Each step increases the number until it becomes -1
            steps += abs(arr[i]) - 1;
            // Multiply product by -1 since this negative affects the overall sign
            mul *= -1;
        }
        else {
            // If the number is zero, count it
            // Later we will decide whether to convert it to 1 or -1
            count_zero++;
        }
    }

    // After adjusting all numbers, check the total sign
    if(mul == -1 && count_zero == 0) {
        // If there are an odd number of negatives and no zeros:
        // Flip one -1 to 1 (this costs 2 steps) to make the total product positive
        steps += 2;
    }
    else {
        // If zeros exist, use one of them to "fix" the negative product cheaply
        // or if the product is already positive, just convert all zeros to 1
        steps += count_zero;
    }

    cout << "Minimum steps = " << steps << endl;

    return 0;
}
// ⭐️⭐️Concept :
// Maine zero ko chor k sab ko sab element ko multiply kr diya now:
// if multiply -ve h and zero present nhi h to unfortunately humme +2 add krna hoga bcoz ek -ve number ko hum -1 tk to le gye the but usko +1 tk le jana hoga produnt ko +1 bnanae k liye
// if multiply -ve h aur agar zero h to ek zero ko 0 to -1 bna dunga jiske liye 1 step lge
// if multiply +ve h aur zero h to zero ko 0 to +1 bnega jiskwe liye 1 step he lgega