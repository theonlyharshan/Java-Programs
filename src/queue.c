#include <stdio.h>

#define SIZE 5

int queue[SIZE];
int front = -1;
int rear = -1;


void enqueue(int value)
{
    if (rear == SIZE - 1)
    {
        printf("Queue is Full\n");
    }
    else
    {
        if (front == -1)
            front = 0;

        rear++;
        queue[rear] = value;

        printf("%d inserted into queue\n", value);
    }
}

void dequeue()
{
    if (front == rear)
    {
        printf("Queue is Empty\n");
    }
    else
    {
        printf("%d deleted from queue\n", queue[front]);
        front++;
    }
    
}

void display()
{
    int i;

    if (front == -1)
    {
        printf("Queue is Empty\n");
    }
    else
    {
        printf("Queue: ");

        for (i = front; i <= rear; i++)
        {
            printf("%d ", queue[i]);
        }

        printf("\n");
    }
}


int main(){
    int en;
    int de;
    int dis;
    int ex=0;


    while(ex!=4){
        printf("1 for enqueue \n");
        printf("2 for dequeue \n");
        printf("3 for display \n");
        printf("4 for exit\n");
        int n;
        scanf("%d",&n);

        if(n==1){
            scanf("%d",&en);
            enqueue(en);

        }
        else if(n==2){
            dequeue();
        }
        else if(n==3){
            display();
        }
        else if(n==4){
            ex=4;
        }

    }
}