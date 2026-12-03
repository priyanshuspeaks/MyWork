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
    // now storing address of pikachu dabba of pokemon datatype using pointer
    pokemon* x = &pikachu; // x mai pikachu k andar wale phyle datatype dabbe(yha int hp) ka address store hoga - pikachu ka address mtlb yha pikachu daabe m first int hp bnega so int hp ka adddress will be the address of pikachu jo ke ek single address hoga aur whi x dabbe m jake store hoga. kyuki pikachu dabbe ka address yani uske andar k 1st dabbe ka address humme pta h iska mtlb hum pikachu dabbe m jo different datatype k dabbe h humme automatically sab ka address pta ho chuke h. so we can acces any of the value using pointer

    printf("x - %p\n",x);
    printf("pikachu - %p\n\n",&pikachu);

    pikachu.hp = 60;
    pikachu.attack = 70;
    pikachu.speed = 100;
    pikachu.tier = 'A';
    strcpy(pikachu.name,"Pikachu");

    // Printing address of each (see the continious memory allocation) :
    printf("hp - %p\n",&pikachu.hp);
    printf("attack - %p\n",&pikachu.attack);
    printf("speed - %p\n",&pikachu.speed);
    printf("tier - %p\n",&pikachu.tier);
    printf("name - %p\n",&pikachu.name);

    return 0;
}