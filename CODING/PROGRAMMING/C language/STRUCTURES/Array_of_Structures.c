#include<stdio.h>
#include<string.h>
int main(){
    typedef struct pokemon{
        int attack;
        int hp;
        int speed;
        char tier;
        char name[20];
    } poke;

    // when we need multiple variables (dabbe) of specific datatype, than we form array of that datatype (ofstructure)
    poke arr[3]; // arr[0], arr[1], arr[2] three continious pokemon datatype k dabbe bn gye - for eg: arr[0] ek pokemon type datatype h so arr[0] ke andar seperate attack,hp,speed,tier and name hoga he

    // initialisizing values to those dabbe of aarray:
    arr[0].attack = 50;
    arr[0].hp = 50;
    arr[0].speed = 80;
    arr[0].tier = 'A';
    //for name
    strcpy(arr[0].name,"charizard");

    arr[1].attack = 150;
    arr[1].hp = 100;
    arr[1].speed = 130;
    arr[1].tier = 'S';
    //for name
    strcpy(arr[1].name,"mewtwo");

    arr[2].attack = 50;
    arr[2].hp = 30;
    arr[2].speed = 80;
    arr[2].tier = 'B';
    //for name
    strcpy(arr[2].name,"pikachu");

    // Now to print these 4 dabbe:
    for(int i=0; i<3; i++){
        printf("%s\n",arr[i].name);
        printf("Attack is : %d\n",arr[0].attack);
        printf("hp is : %d\n",arr[0].hp);
        printf("Speed is : %d\n",arr[0].speed);
        printf("Tier is : %c\n\n",arr[0].tier);
    }
    
    return 0;
}