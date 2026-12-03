// Array mai continious memory allocation hote h.
// so sabhi array ke index continious pattern m 4 bytes leke rehte h in memory

int main(){
    int arr[5] = {1,2,3,1,2};
    printf("%p\n",&arr[0]);
    printf("%p\n",&arr[1]);
    printf("%p\n",&arr[2]);
    printf("%p\n",&arr[3]);
    printf("%p\n",&arr[4]);
    return 0;
}
