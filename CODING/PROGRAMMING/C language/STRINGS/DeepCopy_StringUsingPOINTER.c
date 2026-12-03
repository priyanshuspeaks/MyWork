#include<stdio.h>
int main(){
    char* s1 = "college wallah";
    char* s2;
    s2 = s1;
    // modification in s1; :
    s2 = "physics wallah";

    printf("%s\n",s1);
    printf("%s",s2);
    return 0;
}