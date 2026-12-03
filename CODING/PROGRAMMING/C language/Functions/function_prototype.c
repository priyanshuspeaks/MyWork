#include<stdio.h>

int main(){
    void fun(); // called function prototype (jo function call krne wale ho usse just phyle ye likhne se aab function ko khi bhe rakh skte h)
    fun();
    return 0;
}
void fun(){
    printf("Hello");
}