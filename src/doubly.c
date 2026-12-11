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
    struct node *newnode=NULL;
    int n;
    scanf("%d",&n);
    //creationn of first node as head

    head=(struct node *)malloc(sizeof(struct node));
    head->data=10;
    head->prev=NULL;
    head->next=NULL;
    
    temp=head;
    for(int i=0;i<n;i++){
        newnode=(struct node *)malloc(sizeof(struct node));
        int a;
        scanf("%d",&a);
        newnode->data=a;
        newnode->next=NULL;
        newnode->prev = temp;
        temp->next = newnode;
        temp = newnode;
    }
    temp=head;
    while(temp!=NULL){
        printf("%d\t",temp->data);
        temp=temp->next;
    }
    // to insert an node at the begining

    printf("enther a num  to insert at the begining\n");
    int b;
    scanf("%d",&b);
    newnode=(struct node *)malloc(sizeof(struct node));
    newnode->data=b;
    newnode->prev=NULL;
    newnode->next=head;
    head->prev=newnode;
    head=newnode;
    
    printf("the list after inserting at the first position\n");
    temp=head;
    while(temp!=NULL){
        printf("%d\t",temp->data);
        temp=temp->next;
    }
    //currently the temp points the last element
    printf("to insert an element at the last position\n");

    int s;
    scanf("%d",&s);

    newnode=(struct node *)malloc(sizeof(struct node));
    newnode->data=s;
    newnode->next=NULL;
    newnode->prev=temp;
    temp->next=newnode;
    
    printf("the updated list is\n");
    temp=head;
    while(temp!=NULL){
        printf("%d\t",temp->data);
        temp=temp->next;
    }
    printf("\n");
    temp=newnode;
    while(temp!=NULL){
        printf("%d\t",temp->data);
        temp=temp->prev;
    }




}