#include<stdio.h>
struct node{
    int data;
    struct node *next;
};

int main(){
    struct node *head=NULL;
    struct node *temp=NULL;
    struct node *newnode=NULL;
    struct node *temp1=NULL;

    int n;
    scanf("%d",&n);
    head=(struct node *)malloc(sizeof(struct node));
    head->data=n;
    head->next=NULL;
    temp=head;

    for(int i=0;i<5;i++){
        int a;
        sacnf("%d",&a);
        newnode=(struct node *)malloc(sizeof(struct node));
        newnode->data=a;
        newnode->next=NULL;
        temp=newnode;
    }

    temp=head;
    //insertion at position 3
    for(int i=0;i<3;i++){
        temp=temp->next;
        temp1=temp->next;
        if(i==2){
            int s;
            scanf("%d",&s);
            newnode=(struct node *)malloc(sizeof(struct node));
            newnode->data=s;
            newnode->next=temp1;
            temp->next=newnode;


        }
    }

}