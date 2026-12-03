// ⭐️⭐️Structures are passed by value but we can made it PASS BY REFERENCE using POINTERS.

// ⭐️By the help of Pointers we can : Access/initialize/modify any paremeters of structures.

#include<stdio.h>
#include<string.h>

typedef struct pokemon{
        int hp;
        int attack;
        int speed;
        char tier;
        char name[20];
    } pokemon;

void change(pokemon* p){ // 👉 similar as int* x - yha datatype pokemon h na : pokemon* p = &pikachu , where &pikachu jo maine funcn m pass kiya h see change funcn in main funcn
    //**NOTE : (*p).something =  x->something

    p->hp = 70;       //(*p).hp = 70;
    p->attack = 90;  //(*p).attack = 80;
    p->speed = 110;  //(*p).speed = 110;
    p->tier = 'S';  //(*p).tier = 'S';
    strcpy(p->name,"Raichu");
}

int main(){
    pokemon pikachu;
    pikachu.hp = 60;
    pikachu.attack = 80;
    pikachu.speed = 100;
    strcpy(pikachu.name,"Pikachu");

    printf("%d\n",pikachu.hp);
    printf("%d\n",pikachu.attack);
    printf("%d\n",pikachu.speed);
    printf("%s\n",pikachu.name);

    change(&pikachu); // value going to be changed  -> IMP**🌟🌟 Hence Structures follow pass by reference if we use pointers ( pass pointers in function bcoz it pass the address store which is store in it)
    printf("%d\n",pikachu.hp);
    printf("%d\n",pikachu.attack);
    printf("%d\n",pikachu.speed);
    printf("%s\n",pikachu.name);
    

    return 0;
}