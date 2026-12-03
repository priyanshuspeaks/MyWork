#include<iostream>
using namespace std;
int main(){

    int n;
    cout << "Enter no. of rows : ";
    cin >> n;
    for(int i=1; i<=n; i++){
        for(int j=1; j<=2*i-1; j++){
             if(j%2!=0) 
                cout << j << " ";
        }
        cout << endl;
    }

// M#2: Without ultering basic structure of Triangle format
    for(int i=1; i<=n; i++){
        for(int j=1; j<=i; j++){
            cout << 2*j-1 << " "; // each row m jo series h usko he maine AP consider kra
        }
        cout << endl;
    }

//M#3: By AP:
    for(int i=1; i<=n; i++){
        int ap = 1; // kyuki each row m number 1 se he start ho rhe h
        for(int j=1; j<=i; j++){ // kyuki mai j ko print nhi kr rha so to ye loop bass baas ess liye h ke mamare ap ke kitne terms print hone wakle h andar
                cout << ap << " "; 
                ap += 2;
        }
        cout << endl;
    }
}



        