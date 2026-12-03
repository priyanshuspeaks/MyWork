// What is a Structure in C?
// A structure in C is a user-defined data type that allows you to group different types of variables (int, float, char, etc.) under a single name. It is defined using the struct keyword.
// you can work with different datatypes in one thing (Structure Advantage: Structures can store multiple data types in a single unit.)
// Structures allow passing an entire set of related data to functions instead of multiple parameters.
// Structures form the base for advanced data structures like linked lists, trees, stacks, and queues, which cannot be implemented using arrays alone.

// multiple objects ka different data ko store krna ho jinka same same type ka data ho tab structures ko use m lete h

#include<stdio.h>
int main(){

    struct pokemon{ // user defined data type - mtlb: yha maine khud ka ek pokemon datatype bnaya h jaise int,float hote h na waise he
        int attack;
        int hp;
        int speed;
        char tier; // G,S,A,B,C,D
    };

    struct pokemon pikachu; // Declaration - yha maine pokemon datatype store krne k liye ek pikache name ka big dabba bnaya (jisme 3 khache honge hp,attack,spped store krne k liye)
    // **NOTE : pikachu name k big dabbe m 3 dabbe honge wo continious memory allocation m honge - so 1 of address know we can easily find the others
    // Initialisation:
    pikachu.attack = 60;
    pikachu.hp = 50;
    pikachu.speed = 100;
    pikachu.tier = 'A';

    printf("%d\n",pikachu.attack);

    struct pokemon charizard;
    charizard.attack = 130;
    charizard.hp = 80;
    charizard.speed = 80;
    charizard.tier = 'S';

    printf("%c\n",charizard.tier);

    // Taking input fdrom use :

    struct pokemon mewtwo;
    printf("Enter mewtwo attack : ");
    scanf("%d",&mewtwo.attack);
    printf("Enter mewtwo hp : ");
    scanf("%d",&mewtwo.hp);
    printf("Enter mewtwo speed : ");
    scanf("%d",&mewtwo.speed);
    printf("Enter mewtwo tier : ");
    scanf(" %c",&mewtwo.tier); // space before %c is must bcoz : When scanf("%c", &mewtwo.tier); runs, it immediately reads that leftover \n, instead of waiting for new input. The leading space in " %c" tells scanf to ignore any whitespace characters (spaces, tabs, newlines) before reading the actual character input.

    printf("\nmewtwo attack is %d\n",mewtwo.attack);
    printf("mewtwo hp is %d\n",mewtwo.hp);
    printf("mewtwo speed is %d\n",mewtwo.speed);
    printf("mewtwo tier is %c\n",mewtwo.tier);

    // mewtwo.attack = 200;
    // mewtwo.hp = 150;
    // mewtwo.speed = 180;
    // mewtwo.tier = 'G';

    return 0;
}
// ⭐️⭐️ NOTE : instead of using this:
/* pikachu.attack = 60;
    pikachu.hp = 50;
    pikachu.speed = 100;
    pikachu.tier = 'A';
    strcpy(pikachu.name,"PIKACHU");
    
    we can use : 
    struct pokemon pikachu = {60,50,100,'A',"PIKACHU"};
    ***NOTE : 1.values continious manner m he hone chaiye jaise tumne uske datatype ko bnaya h  
              2. in betwwen kka koi bhe element skip nhi kr skte , agar krna h to wha se last tk pura krna hoga
              3. i mean : {1,2,3,4,5}✅  {1,2,4,5}❌  {1,2,3}✅
    */

// ⭐️NOTE : we should prefer this
// struct pokemon{ 
//         int attack;
//         int hp;
//         int speed;
//         char tier; // G,S,A,B,C,D
//     } pikachu, charizard, newtwo;

// so abb alag se struct pokemon pikachu; etc nhi likhna prega



 