#include<stdio.h>
int main(){

    typedef struct pokemon{ // user defined data type - mtlb: yha maine khud ka ek pokemon datatype bnaya h jaise int,float hote h na waise he
        int attack;
        int hp;
        int speed;
        char tier; // G,S,A,B,C,D
        char name[25];
    } pokemon;

    pokemon a,b,c;

    a.attack = 60;
    a.hp = 50;
    a.speed = 100;
    a.tier = 'A';
    strcpy(a.name,"mewtwo");

//👉when you want to copy every stats of a pokemon to b pokemon than :
    // Dont do this -:
    // a.attack = 60;
    // a.hp = 50;
    // a.speed = 100;
    // a.tier = 'A';

    // Do this :
     b = a; //🌟Deep Copy

//👉when you want a pokemon who have all stats same but 1 is different, just do the same and after that update the one stat
    c = a;
    strcpy(c.name,"Venusaur");


    return 0;
}