#include<stdio.h>
int main(){
    char str[] = "Physics Wallah";
    //predict the output for : 
    str[0] = 'M';
    str[1] = 97;
    
    int i=0;
    while(str[i] != '\0'){
        // NOTE : In print you can use any of these way :
        // printf("%c",i[str]);
        // printf("%c",*(i+str));
        // printf("%c",*(str+i));
        printf("%c",str[i]);
        i++;
    }
    return 0;
}