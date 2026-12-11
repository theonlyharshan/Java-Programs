#include <stdio.h>

int main() {
    int n, m;

    printf("Enter number of processes: ");
    scanf("%d", &n);

    printf("Enter number of resources: ");
    scanf("%d", &m);

    int allocation[n][m];
    int max[n][m];
    int need[n][m];
    int available[m];
    int finish[n];
    int safeSequence[n];

    // Input Allocation matrix
    printf("\nEnter Allocation Matrix:\n");
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < m; j++) {
            scanf("%d", &allocation[i][j]);
        }
    }

    // Input Max matrix
    printf("\nEnter Max Matrix:\n");
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < m; j++) {
            scanf("%d", &max[i][j]);
        }
    }

    // Input Available
    printf("\nEnter Available Resources:\n");
    for (int j = 0; j < m; j++) {
        scanf("%d", &available[j]);
    }

    // Calculate Need = Max - Allocation
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < m; j++) {
            need[i][j] = max[i][j] - allocation[i][j];
        }
    }

    // Display Need Matrix
    printf("\nNeed Matrix:\n");
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < m; j++) {
            printf("%d ", need[i][j]);
        }
        printf("\n");
    }

    // Initially, no process is finished
    for (int i = 0; i < n; i++) {
        finish[i] = 0;
    }

    int count = 0;

    // Banker's Algorithm
    while (count < n) {

        int found = 0;

        for (int i = 0; i < n; i++) {

            if (finish[i] == 0) {

                int canFinish = 1;

                // Check Need <= Available
                for (int j = 0; j < m; j++) {
                    if (need[i][j] > available[j]) {
                        canFinish = 0;
                        break;
                    }
                }

                // If process can finish
                if (canFinish) {

                    printf("\nP%d can finish.", i);

                    // Release allocated resources
                    for (int j = 0; j < m; j++) {
                        available[j] += allocation[i][j];
                    }

                    safeSequence[count] = i;
                    finish[i] = 1;
                    count++;
                    found = 1;

                    printf(" New Available: ");

                    for (int j = 0; j < m; j++) {
                        printf("%d ", available[j]);
                    }

                    printf("\n");
                }
            }
        }

        // No process can finish -> unsafe state
        if (found == 0) {
            printf("\nSystem is NOT in a safe state.\n");
            return 0;
        }
    }

    // Safe state
    printf("\nSystem is in a SAFE state.\n");

    printf("Safe Sequence: ");

    for (int i = 0; i < n; i++) {
        printf("P%d", safeSequence[i]);

        if (i != n - 1) {
            printf(" -> ");
        }
    }

    printf("\n");

    return 0;
}
