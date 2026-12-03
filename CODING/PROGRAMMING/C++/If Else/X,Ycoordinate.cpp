// given a point (x,y), write a program to find out if lies in the 1st, 2nd , 3rd or 4th quadrant or on the x axis or y axis oR at the origin.
#include<iostream>
using namespace std;
int main(){
    int x, y;
    cout << "Enter the X coordinate of the point : ";
    cin >> x;
    cout << "Enter the Y coordinate of the point : ";
    cin >> y;

    if(x==0 && y==0) cout << "Point lies on the Origin";
    else if (x==0) cout << "Point lies on the Y axis";
    else if (y==0) cout << "Point lies on the X axis";
    else if(x>0 && y>0) cout << "Point lies in the 1st quadrant";
    else if(x<0 && y>0) cout << "Point lies in the 2nd quadrant";
    else if(x<0 && y<0) cout << "Point lies in the 3rd quadrant";
    else cout << "Point lies on the 4th quadrant";
}