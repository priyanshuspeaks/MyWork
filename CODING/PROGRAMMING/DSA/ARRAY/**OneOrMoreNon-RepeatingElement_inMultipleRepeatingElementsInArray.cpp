// For elements can be repeated more than twice (like 3 times, 4 times, or any number)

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

    //⭐️ NOTE : 1. count == 1 → means element is non-repeating (only itself matched). count greater than 1 means duplicate element found
    //         2. here we r not using count = 0 with j = i+1 bcoz each number k liye hume each and every elemnt ko check krna hota start to end. Eg: {2,5,3,4,5,6} agar 2nd wale 5 k liye loop chalu aur usse index se chala du to previous 5 check hone se reh jayega and ans wrong ayega
    
    cout << "Non-repeating elements are: ";
    for(int i = 0; i < n; i++) {
        int count = 0;

        for(int j = 0; j < n; j++) {
            if(arr[i] == arr[j]) {
                count++;
            }
        }

        if(count == 1) {
            cout << arr[i] << " ";
        }
    }

    return 0;
}