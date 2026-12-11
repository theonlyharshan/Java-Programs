#include<stdio.h>
int queue[5];
    int front =-1;
    int rear=-1;

void enqueue(int e){
    if(front==-1){
        front=0;
    }
    rear++;
    queue[rear]=e;
}

void dequeue(){
    if(front==-1){
        printf("empty");
        
    }
    else{
        printf("the dequeue element %d",queue[front]);
        
        if(front==rear){
            front=-1;
            rear=-1;
        }
        else{
            front++;
        }
    }
}

void display(){
    if(front==-1){
        printf("empty");

    }
    else{
        for(int i=front;i<=rear;i++){
            printf("%d",queue[i]);
        }
    }
}

int main(){
    enqueue(10);
    enqueue(20);
    enqueue(30);
    enqueue(40);

    dequeue();
    dequeue();

    display();
   

}