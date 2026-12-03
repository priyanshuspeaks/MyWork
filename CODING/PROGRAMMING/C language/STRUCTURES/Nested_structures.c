// agar humare pass car ke features ka datatype h to supercar ka datatype bnane k liye kya dubara se pura likhna prega? NHI bcoz suparcar m extra featues honge baki to whi cars wale features honge na so:
// we can use datatype of  cars in making datatype of supercars

#include<stdio.h>
#include<string.h>

int main(){
    typedef struct pokemon{
        int hp;
        int speed;
        int attack;
        char tier;
        char name[15];
    } pokemon;

    typedef struct legendarypokemon{
        pokemon normal;
        char ability[100];
    } legendarypokemon;

    typedef struct godpokemon{
        legendarypokemon legend;
        int specialattack;
    } godpokemon;

    // Now how to acccess these : (lets breakn down godpokemon)
    godpokemon arceus;
    arceus.specialattack = 300;
    strcpy(arceus.legend.ability,"Turn anyone to stone");
    arceus.legend.normal.hp = 200;
    arceus.legend.normal.attack = 250;
    arceus.legend.normal.speed = 220;
    arceus.legend.normal.tier = 'G';


    return 0;
}