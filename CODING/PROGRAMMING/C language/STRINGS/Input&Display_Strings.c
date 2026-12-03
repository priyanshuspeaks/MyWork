#include<stdio.h>
int main(){
    // One Method to display an string :
    char arr[] = {'I',' ','K','n','o','w','\0'};
    int i=0;
    while(arr[i] != '\0'){
        printf("%c",arr[i]);
        i++;
    }

    // Best Method :
    char Arr[] = " I am the best";
     int i=0;
    while(Arr[i] != '\0'){
        printf("%c",Arr[i]);
        i++;
    }

    // ** Imp. NOTE : 
    // 1. computer '\0' ko automatically include kr deta h string m as last character element so alag se likhna jaruri nhi.jab loop m print krane ka condition likhenge to automatically end kr dega jab '\0' tk pauchega
    // 2. For eg : (arr[i]= "x y z") yha z ke baad ek aur character computer lga dega that is '\0'
    // 3. so number of elemnts in string is 6 and not 5 
    // 4. arr[i]={'H','Y','Y'} - agar esai initialize kre to computer '\0' nhi lgaega automatically. so in this case we need to add '\0' as an ending element in string 
    // 5. str[50] = "CollegeWallah" mai clearly 14 elements h to computer 13 element k just baad automatically '\n' lga dega.

    return 0;
}