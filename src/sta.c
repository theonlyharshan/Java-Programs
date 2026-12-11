#include<stdio.h>
#define SIZE 5

int top=-1;
int stack[SIZE];


int isfull(){
    if( top==SIZE-1){
        return 1;
    }
    else{
        return 0;
    }
}

int isempty(){
    if(top==-1){
        return 1;
    }
    else{
        return 0;
    }
}

void push(int data){
    if(isfull()){
        printf("Stack is full\n");
    }
    else{
        top++;
        stack[top]=data;
    }
}

void display(){
    if(isempty()){
        printf("Stack is empty\n");
    }
    else{
        for(int i=top;i>=0;i--){
            printf("%d",stack[i]);
        }
        printf("\n");
    }

}

void pop(){
    if(isempty()){
        printf("the stack is empty\n");

    }
    else{
        printf("%d is the poped element\n", stack[top]);
        top--;
    }
}

void peek(){
    if(isempty()){
        printf("the stack is empty\n");
    }
    else{
        printf("%d is the top element\n",stack[top]);
    }
}
int main(){
    push(10);
    push(20);
    push(30);

    display();

    pop();

    peek();

    display();
}


