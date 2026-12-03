#include<iostream>
void swap(int* a, int* b){
    // Pointer acces the value from address stored in int* variable
    int temp = *a;
    *a = *b;
    *b = temp;
}

using namespace std;
int main(){
    int n1 = 5;
    int n2 = 10;
    swap(&n1,&n2);

    cout << "n1 and n2 is: " << n1 << " and " << n2;
}

