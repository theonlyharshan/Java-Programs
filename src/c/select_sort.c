#include <stdio.h>

int main() {
    int arr[5] = {20, 30, 50, 40, 10};
    int n = 5;
    int min;
    int temp;

    for (int i = 0; i < n - 1; i++) {
        min = i;

        for (int j = i; j < n; j++) {
            if (arr[j] < arr[min]) {
                min = j;
            }
        }

        temp = arr[i];
        arr[i] = arr[min];
        arr[min] = temp;
    }

    for (int i = 0; i < n; i++) {
        printf("%d ", arr[i]);
    }

    return 0;
}