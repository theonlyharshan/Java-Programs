#include<stdio.h>
#include<stdlib.h>
struct node{
    int data;
    struct node * next;
};

int main(){
    struct node * head;
    struct node * temp;
    struct node *temp1;
    struct node * newnode;

    head=(struct node *)malloc(sizeof(struct node));
    head->data=10;
    head->next=NULL;
    temp=head;

    int n;
    scanf("%d",&n);
    int a;
    for(int i=0;i<n;i++){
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

    while(temp->next!=NULL && temp->next->next!=NULL){
        temp=temp->next;
    }
    temp1=temp->next;
    if(temp!= NULL){
        temp->next=NULL;
        free(temp1);
    }

    temp=head;
    while(temp!=NULL){
        printf("%d",temp->data);
        temp=temp->next;
    }


}