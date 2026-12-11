#include<stdio.h>
#include<stdlib.h>
struct node{
    int data;
    struct node *next;
};
struct node *top=NULL;
struct node *newnode=NULL;
struct node *temp=NULL;

void push(int v){
    
    newnode=(struct node *)malloc(sizeof(struct node));
    newnode->data=v;
    newnode->next=top;
    top=newnode;

}

void pop(){
    printf("%d\n",top->data);
    temp=top;
    top=top->next;
    free(temp);


}


int main(){
   
    int n=10;
    top=(struct node *)malloc(sizeof(struct node));
    top->data=n;
    top->next=NULL;
    push(20);
    push(30);
    push(40);
    pop();

    while(top!=NULL){
        printf("%d",top->data);
        top=top->next;
    }

    
}