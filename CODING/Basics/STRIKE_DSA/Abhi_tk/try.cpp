#include<iostream> 
using namespace std;
int main(){
    // int marks;
    // cout << "Enter your marks : ";
    // cin >> marks;

    // if(marks>90) cout << "A+";
    // else if (marks>80) cout << "A";
    // else if (marks>70) cout << "B+";
    // else if (marks>60) cout << "B";
    // else cout << "C";

    // 1-Mon, 2- Tue ... 7-sun ... else invalid day

    int day;
    cout << "Enter a day : ";
    cin >> day;

    switch(day)
    {
        case 1:{
            cout << "Monday";
            break;
        }
            
        case 2:{
            cout << "Tuesday";
            break;
        }
            
        case 3:{
            cout << "Wednesday";
            break;
        }
            
        case 4:{
            cout << "Thursday";
            break;
        }
            
        case 5:{
            cout << "Friday";
            break;
        }
            
        case 6:{
            cout << "Saturday";
            break;
        }
            
        case 7:{
            cout << "Sunday";
            break;
        }
            
        default:{
            cout << "Invalid day";
            break;
        }
    }   

   