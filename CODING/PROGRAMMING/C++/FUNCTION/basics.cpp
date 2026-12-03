#include<iostream>
using namespace std;

int sum(int x, int y){ // Here x and y are Formal Parameters (dabbe)
    // 🌟Note: yha x and y alag different dabbe bane hue h jo ke a and b se koi relation nhi rakhte h , bass a and b ke values pass by value se x and y m dal de gye h
    // so agar a and b mai ess pass by value method se kuch change krna ho to hum wo nhi kr skte bcoz change x and y m ayega na ke a and b mai.
    return x+y;
    // What is return type? - koi bhe funcn mai jab hum return krte h jab funcn end hone wala hota h to wo ya to int,char,float return kr skta h usse ko return type of that funcn bolte h { eg: char funcn() -> to ye end m character return krega }
}
int main(){
    int n1;
    cout << "Enter 1st number : ";
    cin >> n1;
    int n2;
    cout << "Enter 1st number : ";
    cin >> n2;
    int ans = sum(n1,n2); // Here n1 & n2 are Actual Parameters (values)
    // And this is known as "Pass by value" - bcoz funcn ke dwara values pass ke ja rhe h
    // 🌟Note: n1 and n2 dabbe nhi jayenge function m bass unke value copy hoke jayegi kise new dabbe m jo ke uss funcn m bnega
    cout << "Sum is : " << ans << endl;
}