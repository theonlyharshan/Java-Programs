#include <stdio.h>

int main()
{
    int n;
    int bt[20], wt[20], tat[20], ct[20];
    int i;

    printf("Enter number of processes: ");
    scanf("%d", &n);

    
    for(i = 0; i < n; i++)
    {
        printf("Enter Burst Time for P%d: ", i + 1);
        scanf("%d", &bt[i]);
    }

   
    wt[0] = 0;

    
    for(i = 1; i < n; i++)
    {
        wt[i] = wt[i - 1] + bt[i - 1];
    }

    
    for(i = 0; i < n; i++)
    {
        tat[i] = wt[i] + bt[i];

        if(i == 0)
            ct[i] = bt[i];
        else
            ct[i] = ct[i - 1] + bt[i];
    }

    printf("\nProcess\tBT\tWT\tTAT\tCT\n");

    for(i = 0; i < n; i++)
    {
        printf("P%d\t%d\t%d\t%d\t%d\n",
               i + 1, bt[i], wt[i], tat[i], ct[i]);
    }

    return 0;
}