#include<stdio.h>
#define max 5
int top=-1;
int stack[max];
void push(int v){
    if(top==max-1){
        printf("stackoverflow");
        break;

    }
    top++;
    stack[top]=v;
}
void pop(){
    if(top==-1){
        printf("underflow");
    }
    printf("%d",stack[top]);
    top--;
}
void display(){
    for(int i=top;i>=0;i--){
        printf("%d",stack[top]);
    }
}
int main(){
    
    int v;
    scanf("%d",&v);
    push(v);
    pop();
    display();
}