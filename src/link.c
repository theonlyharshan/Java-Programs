#include<stdio.h>
#include<stdlib.h>
struct node{
    int data;
    struct node *next;
};

int main(){
    struct node *head;
    struct node *temp;
    struct node *newnode;
    struct node *temp1;

    //cfreating head of first node

    int n;
    scanf("%d",&n);
    head=(struct node *)malloc(sizeof(struct node));
    head->data=n;
    head->next=NULL;
    temp=head;

    //for inserting multiple elements
    
    for(int i=0;i<5;i++){
        int a;
        scanf("%d",&a);
        newnode=(struct node *)malloc(sizeof(struct node));
        newnode->data=a;
        newnode->next=NULL;
        temp->next=newnode;
        temp=newnode;
    }

    //displaying

    temp=head;
    while(temp!=NULL){
        printf("%d",temp->data);
        temp=temp->next;
    }
    printf("\n");
    //insertion at first

    int s=3;
    newnode=(struct node *)malloc(sizeof(struct node));
    newnode->data=s;
    newnode->next=head;
    head=newnode;
    temp=head;

    //insertion at given position

    for(int i=0;i<2;i++){
        temp=temp->next;
        temp1=temp->next;
        if(i==1){
            
            int d=100;
            newnode=(struct node *)malloc(sizeof(struct node));
            newnode->data=d;
            temp->next=newnode;
            newnode->next=temp1;
            
        }
    }
    temp=head;
    while(temp!=NULL){
        printf("%d\t",temp->data);
        temp=temp->next;
    }



}