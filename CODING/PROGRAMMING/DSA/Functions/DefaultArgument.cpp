#include<iostream>
using namespace std;
void print(int num=5){
    for(int i=1; i<=num; i++){
        cout << i << " ";
    }
}
int main(){
    int num;
    cout << "Enter a number : ";
    cin >> num;
    
    print(num); // print 1 to n;
    cout << endl;
    print(); // print 1 to 5 : if no argument given so funcn take the default argument(if given, here already given i.e. num=5) 
}