#include<stdio.h>
int main(){
     // In normal initialisation we can modify individual characters but not the Entire string.
     char str[] = "college wallah";
     str[0] = 'D'; //✅
    //  str = "Physics wallah"; ❌ **IMP
    printf("%s\n",str);

    // BUT in Pointer initialisation, we can modify entire string but not the individual characters. (actually m hum string ko modify nhi krte pointer k dwara balki new string banwa k pointer ko uspe point krwa dete h )
    char *ptr = "Physics wallah"; // this step signifies that ek string form ho gye memory m that contains (Physics wallah) usko ptr pointer point kr rha h (2nd way to think : memory m khi "physics wallah" string bane then uske address ko char* ptr dabbe m dal diya )
    printf("%s\n",ptr); 
    ptr = "GATE wallah"; //✅ //Instead of modifying the original string(physics wallah), you can change the pointer to point to a different string here pointer is changed to point another string (GATE wallah): (Pointer change the address to which they point after initialising a new character array!) {2nd way to thinkl : "GATE wallah" name ke new string bane khi dusre jhage memory m uske address ko ptr dabbe m dal do, kyuki phyle "physics wallah" ka address dala hua tha usko hata ke new string ka address dal diya gya so previous wala lost ho jayega }
    // ptr[0] = 'D'; ❌
    // *ptr = "GATE wallah"; ❌ ye bhe nhi kr skta bcoz kise character pe point krke uske jhage string nhi dal skte
    printf("%s\n",ptr); // since aab ptr GATE wallah string ko point kr rha h to usko uss string k bare m pta h bcoz of address of the 1st element so %s se wo string print ho jayega. to aab agar m pointer print krunga to GATE wallah print hoga na ke physics wallah bcoz maine pointer ko wha se hata ke different string (GATE wallah pe point kra diya tha)

    
    char str[] = "college wallah"; // str name ka ek string memory m bna
    char* p = str; // char* p dabba m string str ka address store kra or say string str ka 1st element ka address store hua h
    *p = 'Q'; // uss char* p daabe k andar jo address h wo ek string ka h yani string k first element ka address h jo ke ek character h jispe ke pointer p point kr rha h so usko pointer *p ke help se change krke Q kr do
    printf("%s",str); // now string will be Qollege wallah
    

    return 0;
}
    //CONCEPT:
    // char *ptr = "Physics";
    // 	ptr does not store the string itself, but rather stores the address of the first character 'P' in "Physics"
    //  The string "Physics" is in read-only memory, so modifying ptr[0] or any is not allowed.
    // If you just need a pointer to a string without modifying it, using char *ptr = "Physics"; is fine.