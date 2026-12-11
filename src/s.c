#include<stdio.h>

int stack[5];
int stack1[5];
int top=-1;
int top1=0;

int isfull(){
    if(top==5-1){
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

void push(int v){
    if(isfull()){
        printf("overflow");
    }
    else{
        top++;
        stack[top]=v;
    }
}

void pop(){
    if(isempty()){
        printf("underflow");
    }
    else{
        printf("%d",stack[top]);
        printf("\n");
        top--;
    }
}

void display(){
    if(isempty()){
        printf("empty");

    }
    else{
        for(int i=top;i>=0;i--){
            printf("%d",stack[i]);
            stack1[top1++]=stack[i];
        }
        printf("\n");
        for(int i=top1-1;i>=0;i--){
            printf("%d\n",stack1[i]);
        }
    }
}
int main(){
    push(10);
    push(20);
    push(30);

    
    display();


}