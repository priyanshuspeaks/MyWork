// memeory ko bachane k liye union ka use m lete h

// union is completely same as structure but with one difference is that it can only store one of the datatype (largest) in user defined datatype 

#include<stdio.h>
#include<string.h>
int main(){

    typedef union pokemon{ // user defined data type - mtlb: yha maine khud ka ek pokemon datatype bnaya h jaise int,float hote h na waise he
        int attack;
        int hp;
        int speed;
        char tier; // G,S,A,B,C,D
        char name[15];
    } pokemon;

    pokemon pikachu;
    pikachu.attack = 80;
    pikachu.hp = 120;
    pikachu.speed = 100;
    pikachu.tier = 'A';
    strcpy(pikachu.name, "Pikachu bro!");

    printf("%d\n",pikachu.attack);
    printf("%d\n",pikachu.hp);
    printf("%d\n",pikachu.speed);
    printf("%c\n",pikachu.tier);
    printf("%s\n",pikachu.name); // last will gona print
    
// ⭐️THEORY :
// union ek baar m ek he parameter ko store krega mtlb :
// How it works:
// 1. union ne phyle dekha ke sbse big size kiska h isme se hp, speed,attack,tier , name in pikachu dabba
// 2. so clearly name ka h so memmory allocated will be 15 (not sum of all)
// 3. so wo sequence order m hp, speed, tier, name ko bherega till the last one but ek baar m ek he store hoga so agla store krne k liye pichla wal hatana prega 
// 4. so jab last wala store ho jata h to whi store ho jata h memory m aur baki nhi


// jo ajib se value tumhe dikh rhe h na wo GARBAGE VALUE h
return 0;
}
    