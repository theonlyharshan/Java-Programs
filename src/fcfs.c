#include <stdio.h>

#define N 5
#define TQ 3

struct Process {
    int pid;
    int at;
    int bt;
    int remaining;

    int ct;
    int tat;
    int wt;
    int rt;

    int first_start;
    int started;
};

int main()
{
    struct Process p[N] = {
        {1, 0, 8, 8, 0, 0, 0, 0, -1, 0},
        {2, 1, 4, 4, 0, 0, 0, 0, -1, 0},
        {3, 2, 9, 9, 0, 0, 0, 0, -1, 0},
        {4, 3, 5, 5, 0, 0, 0, 0, -1, 0},
        {5, 5, 2, 2, 0, 0, 0, 0, -1, 0}
    };

    int queue[100];
    int front = 0, rear = 0;

    int visited[N] = {0};

    int time = 0;
    int completed = 0;

    int context_switches = 0;
    int previous = -1;

    float total_tat = 0;
    float total_wt = 0;
    float total_rt = 0;

    printf("========== ROUND ROBIN SCHEDULING ==========\n");
    printf("Time Quantum = %d ms\n\n", TQ);

    printf("Gantt Chart:\n");

    while (completed < N)
    {
        /*
         * Add processes that have arrived
         * to the ready queue.
         */
        for (int i = 0; i < N; i++)
        {
            if (p[i].at <= time &&
                p[i].remaining > 0 &&
                visited[i] == 0)
            {
                queue[rear++] = i;
                visited[i] = 1;
            }
        }

        /*
         * If ready queue is empty,
         * CPU is idle.
         */
        if (front == rear)
        {
            time++;

            for (int i = 0; i < N; i++)
            {
                if (p[i].at <= time &&
                    p[i].remaining > 0 &&
                    visited[i] == 0)
                {
                    queue[rear++] = i;
                    visited[i] = 1;
                }
            }

            continue;
        }

        int current = queue[front++];

        /*
         * Context switch occurs when
         * the CPU changes process.
         */
        if (previous != -1 && previous != current)
        {
            context_switches++;
        }

        /*
         * Record first start time.
         */
        if (p[current].started == 0)
        {
            p[current].first_start = time;

            p[current].rt =
                time - p[current].at;

            p[current].started = 1;
        }

        /*
         * Execute for Time Quantum
         * or until process finishes.
         */
        int execution_time;

        if (p[current].remaining > TQ)
            execution_time = TQ;
        else
            execution_time = p[current].remaining;

        int start_time = time;

        time += execution_time;

        p[current].remaining -= execution_time;

        printf("%d-%d : P%d\n",
               start_time, time,
               p[current].pid);

        /*
         * Add newly arrived processes
         * to the queue before re-adding
         * the current process.
         */
        for (int i = 0; i < N; i++)
        {
            if (p[i].at <= time &&
                p[i].remaining > 0 &&
                visited[i] == 0)
            {
                queue[rear++] = i;
                visited[i] = 1;
            }
        }

        /*
         * If process is not completed,
         * put it back into the ready queue.
         */
        if (p[current].remaining > 0)
        {
            queue[rear++] = current;
        }
        else
        {
            p[current].ct = time;

            p[current].tat =
                p[current].ct - p[current].at;

            p[current].wt =
                p[current].tat - p[current].bt;

            completed++;

            total_tat += p[current].tat;
            total_wt += p[current].wt;
            total_rt += p[current].rt;
        }

        previous = current;
    }

    printf("\n========== PROCESS TABLE ==========\n");

    printf("Process\tAT\tBT\tCT\tTAT\tWT\tRT\n");

    for (int i = 0; i < N; i++)
    {
        printf("P%d\t%d\t%d\t%d\t%d\t%d\t%d\n",
               p[i].pid,
               p[i].at,
               p[i].bt,
               p[i].ct,
               p[i].tat,
               p[i].wt,
               p[i].rt);
    }

    printf("\n========== PERFORMANCE ==========\n");

    printf("Average Turnaround Time = %.2f ms\n",
           total_tat / N);

    printf("Average Waiting Time    = %.2f ms\n",
           total_wt / N);

    printf("Average Response Time   = %.2f ms\n",
           total_rt / N);

    printf("Context Switches        = %d\n",
           context_switches);

    /*
     * Total CPU busy time =
     * sum of all burst times.
     */
    int total_bt = 0;

    for (int i = 0; i < N; i++)
    {
        total_bt += p[i].bt;
    }

    /*
     * Since there is no idle time,
     * total execution time = 28 ms.
     */
    int total_time = time;

    int idle_time = total_time - total_bt;

    float utilization =
        ((float)total_bt / total_time) * 100;

    printf("CPU Idle Time           = %d ms\n",
           idle_time);

    printf("CPU Utilization         = %.2f%%\n",
           utilization);

    return 0;
}