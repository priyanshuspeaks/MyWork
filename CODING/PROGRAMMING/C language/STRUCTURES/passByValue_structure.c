// ⭐️⭐️Structures are passed by value and not reference (within the funcn)

#include<stdio.h>
#include<string.h>

typedef struct pokemon{
        int hp;
        int attack;
        int speed;
        char tier;
        char name[20];
    } pokemon;

void fun(pokemon p){ // no any use
    printf("%d",p.hp);
    return;
}
void change(pokemon p){ // 👉 IMP*🌟 ye jo function m pokemon bna wo pikachu ke copy h, isliye copy m change to aya within the function but iska orginal waise k waise he reh gya jo ke main funcn m h.
    p.hp = 70;
    p.attack = 90;
    p.speed = 110;
}

int main(){
    pokemon pikachu;
    pikachu.hp = 60;
    pikachu.attack = 80;
    pikachu.speed = 100;
    printf("%d\n",pikachu.hp);
    printf("%d\n",pikachu.attack);
    printf("%d\n",pikachu.speed);

    change(pikachu); // no change in value  -> IMP**🌟🌟 Hence Structures follow PASS BY VALUE and not pass by reference

    printf("%d\n",pikachu.hp);
    printf("%d\n",pikachu.attack);
    printf("%d\n",pikachu.speed);
    

    return 0;
}