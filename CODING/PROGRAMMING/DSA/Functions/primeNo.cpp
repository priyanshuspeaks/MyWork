#include<iostream>
using namespace std;
void primeNo(int n){
    if(n==1 || n==0){
        cout << "Composite No.";
        return;
    }
    //⭐️⭐️NOTE : You only check till the point where the square of the current number (i * i) is still ≤ n. If no factors are found by then, n is prime.
    for(int i=2; i*i<=n; i++){ // bcoz : i * i <= n  ⇨  i <= sqrt(n)
        if(n%i==0){
            cout << "Composite No.";
            return;
        }
    }
    cout << "prime Number";
    return;
}
int main(){
    int num;
    cout << "Enter a number : ";
    cin >> num;

    primeNo(num);
}