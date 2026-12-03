#include<stdio.h>
#include<string.h>
typedef struct pokemon{ // user defined data type - mtlb: yha maine khud ka ek pokemon datatype bnaya h jaise int,float hote h na waise he
        int hp;
        int attack;
        int speed;
        char tier; // G,S,A,B,C,D
        char name[25];
    } pokemon;

int main(){
    pokemon pikachu;
    pokemon* x = &pikachu; // storing address of pikachu in pokemon datatype address store krne wala dabba

    printf("x - %p\n",x);
    printf("pikachu - %p\n\n",&pikachu);

    // pikachu.hp = 60;
    pikachu.attack = 70;

// Giving values (initialising) using pointer:
    // int q =4; int*p = &q; *p = 7; -> now q = 7 not 4
    //similarly:
    (*x).hp = 70; // pikachu.hp = 70;
    printf("%d\n",pikachu.hp);

    // modifying structure using pointer:
    (*x).attack = 120; // previous it was 70
     printf("%d\n",pikachu.attack);
    return 0;
}