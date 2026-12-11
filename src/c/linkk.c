#include<stdio.h>
#include<stdlib.h>
struct node{
    int data;
    struct node *next;
};

int main(){
    int n,i;
    struct node *head;
    struct node *temp;
    struct node *newnode;
    struct node *data;
    head=(struct node *)malloc(sizeof(struct node));
    head->data=0;
    head->next=NULL;
    scanf("%d",&n);
    temp=head;
    for(i=0;i<n;i++){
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
}
