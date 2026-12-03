// Here // 2nd index pe 'k dalna h aur uska aage ke characters ko aage shift krna h

#include<stdio.h>
int main(){
    char str[9] = "college";
    
    // LOGIC : hum kya krenge ke backward chalenge to last element ko pakrenge aur unko uske index se ek aage store kra denge than continue this to index 2 element jo ke 3rd index pe store hoga so atlast 2nd index pe apna i dal denge
    for(int i=8; i>=2; i--){ // 8 bcoz including '\0' charcter as well
        if(i==2) str[i] = 'k';
        else str[i] = str[i-1];
    }
    printf("%s",str);
    return 0;
}