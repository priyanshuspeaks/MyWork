#include<iostream>
using namespace std;
int main(){
//⭐️ :
    // Jab bhe hum value update krte h to phyle wale memory jo bane the jiske koi address hoge wo whi rehte h change nhi hote
    // Eg:
    int x = 13;
    int* p = &x;
    x = 31;
    cout << *p << endl;

//⭐️ : Without accessing x we can change the value of x directly by using pointers.
    cout << "Before : " << x << endl;
    *p = 420;
    cout << "After : " << x << endl;

}