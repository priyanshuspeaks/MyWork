#include<stdio.h>
int main(){
    struct pokemon{
        int hp;
        int attack;
        int speed;
        char tier;
    };
    struct lagendryPokemon{ // lagendary pokemon ka pass wo sab kuch bhe h lekin ek special_attack bhe h to dubara se sab kuch kyu likhu pichla bna hua struct bhe to dal skta hu isme - It is now a different datatype
            int special_attack; 
            struct pokemon x; // nesting of structures - yha struct pokemon ko as a know datatpe m use kr rha hu in struct legendarypokemon(jo khud ek datatype h)
    };
    return 0;
}