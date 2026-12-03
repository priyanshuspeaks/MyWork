#include <stdio.h>

int main(){
    int n, idx, val;

    printf("Enter size of array : ");
    scanf("%d", &n);
    int arr[n];

    printf("Enter elements in array : ");
    for (int i = 0; i < n; i++) scanf("%d", &arr[i]);

    printf("Enter index and value: ");
    scanf("%d %d", &idx, &val);

    if (idx < 0 || idx > n) {
        printf("Insertion is not possible\n");
        return 0;
    }

    for (int i = n; i > idx; i--) arr[i] = arr[i - 1];
    arr[idx] = val;
    n++;

    printf("Array after insertion: ");
    for (int i = 0; i < n; i++) printf("%d ", arr[i]);
    printf("\n");
    return 0;
}
