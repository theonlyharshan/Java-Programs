#include<stdio.h>
#include<stdlib.h>
struct node{
    int data;
    struct node *next;
};

int main(){
    struct node *head=NULL;
    struct node *data=NULL;
    struct node *temp=NULL;
    struct node *temp1=NULL;
    struct node *newnode=NULL;

    int s;
    scanf("%d",&s);
    head =(struct node *)malloc(sizeof(struct node));
    head->data=s;
    head->next=NULL;
    temp=head;

    for(int i=0;i<5;i++){
        int a;
        scanf("%d",&a);
        newnode=(struct node *)malloc(sizeof(struct node));
        newnode->data=a;
        newnode->next=NULL;
        temp->next=newnode;
        temp=temp->next;
    }
    
    temp=head;

    while(temp!=NULL){
        printf("%d",temp->data);
        temp=temp->next;
    }
    temp=head;
    // insert at begining

    int w;
    scanf("%d",&w);
    newnode=(struct node *)malloc(sizeof(struct node));
    newnode->data=w;
    newnode->next=NULL;

    newnode->next=head;
    head=newnode;


    temp=head;

    while(temp!=NULL){
        printf("%d",temp->data);
        temp=temp->next;
    }
    // insert a node at given position
    temp=head;

    int p=3;
    
   

    for(int i=0;i<3-1;i++){
        temp=temp->next;
        temp1=temp->next;
        if(i==2){
            newnode=(struct node *)malloc(sizeof(struct node));
            newnode->data=100;
            temp->next=newnode;
            newnode->next=temp1;

        }
    }
    
    


}