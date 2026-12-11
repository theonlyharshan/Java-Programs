#include<stdio.h>
#define MAX 5

int stack[MAX];
int top=-1;

void push(int n){
    if(top==(MAX-1)){
        printf("stack overflow");
    }
    else{
        top++;
        stack[top]=n;
    }
}

void pop(){
    if(top==-1){
        printf("underflow");
    }
    else{
        printf("%d",stack[top]);
        printf("\n");
        top--;
    }
}

void display(){
    for(int i=top;i>=0;i--){
        printf("%d",stack[i]);
        printf("\n");
    }
}
int main(){
    push(5);
    push(10);
    push(15);
    display();
    pop();

    display();

}

