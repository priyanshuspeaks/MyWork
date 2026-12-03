#include<iostream>
void swap(int* n1, int* n2){
    int* temp = n1;
    n1 = n2;
    n2 = temp;
}

using namespace std;
int main(){
    int n1 = 5;
    int n2 = 10;
    swap(&n1,&n2);

    cout << "n1 and n2 is: " << n1 << " and " << n2;

}