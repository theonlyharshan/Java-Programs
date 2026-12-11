
#include <stdio.h>

int main() {
    int n;
    scanf("%d", &n);

    int arr[n];

    for(int i = 0; i < n; i++) {
        scanf("%d", &arr[i]);
    }

    int arr1[n];
    int k = 0;
    // 1 2 2 3 1
    for(int i = 0; i < n; i++) {
        int flag = 1;

        for(int j = 0; j < k; j++) {
            if(arr[i] == arr1[j]) {
                flag = 0;
                break;
            }
        }

        if(flag == 1) {
            arr1[k] = arr[i];
            k++;
        }
    }

    printf("Unique list: ");

    for(int i = 0; i < k; i++) {
        printf("%d ", arr1[i]);
    }

    return 0;
}
