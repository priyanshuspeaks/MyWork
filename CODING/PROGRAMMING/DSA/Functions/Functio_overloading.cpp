// Same name ka muliple function ho but different in number of parameters is known as Function Overloading
#include<iostream>
using namespace std;
int add(int n1,int n2){
    return n1+n2;
}
int add(int n1, int n2, int n3){
    return n1+n2+n3;
}

int main(){
    cout << add(32,37);
    cout << endl;
    cout << add(2,8,69);

}