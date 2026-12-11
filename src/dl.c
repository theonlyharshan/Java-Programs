#include<stdio.h>
#include<stdlib.h>
struct node{
    int data;
    struct node *next;
    struct node *prev;
};

int main(){
    struct node *head=NULL;
    struct node *temp=NULL;
    struct node *newnode =NULL;

    int n=10;
    head=(struct node *)malloc(sizeof(struct node));
    head->data=n;
    head->prev=NULL;
    head->next=NULL;

    temp=head;

    for(int i=0;i<5;i++){
        int s;
        scanf("%d",&s);
        newnode=(struct node *)malloc(sizeof(struct node));
        newnode->data=s;
        newnode->next=NULL;
        temp->next=newnode;
        newnode->prev=temp;
        temp=newnode;
    }
    
    temp=head;
    while(temp!=NULL){
        printf("%d",temp->data);
        temp=temp->next;
    }
}