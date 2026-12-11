#include<stdio.h>
#include<stdlib.h>
struct node{
    int data;
    struct node *next;

};

int main(){
    struct node *head=NULL;
    struct node *temp=NULL;
    struct node *newnode=NULL;
    int n;
    scanf("%d",&n);
    head =(struct node *)malloc(sizeof(struct node));
    head->data=10;
    head->next=NULL;
    temp=head;

    for(int i=0;i<n;i++){
        newnode=(struct node *)malloc(sizeof(struct node));
        int a;
        scanf("%d",&a);
        newnode->data=a;
        newnode->next=NULL;
        temp->next=newnode;
        temp=temp->next;

    }
    //displaying
    printf("displaying\n");
    temp=head;
    while(temp!=NULL){
        printf("%d\t",temp->data);
        temp=temp->next;
    }
    printf("\n");
   //insertion
   printf("enter any data to be inserted at the first position\n");
    int r;
    scanf("%d",&r);
    newnode=(struct node *)malloc(sizeof(struct node));
    newnode->data=r;
    newnode->next=head;
    head=newnode;
    
    printf("after adding an element at the first position\n");
    temp=head;
    while(temp!=NULL){
        printf("%d\t",temp->data);
        temp=temp->next;
    }
    printf("\n");
   
    //to delete a node from begining
    temp=head;
    head=head->next;
    free(temp);
    temp=head;

    printf("after deletion of the first element\n");
    while(temp!=NULL){
        printf("%d\t",temp->data);
        temp=temp->next;
    }
    printf("\n");
    //searching for a data
    temp=head;
    printf("Enter any element to be searched in the linklist\n");
    int t;
    scanf("%d",&t);
    int c=0;
    while(temp!=NULL){
        if (temp->data==t){
            printf("the element is present: %d",t);
            c+=1;
        }
        temp=temp->next;
    }
    if(c==0){
        printf("the element not found");
    }

    printf("\n");
    //updation
    printf("enter u1 and u2 for updation.\n");
    int u1,u2;
    scanf("%d%d",&u1,&u2);
    temp=head;
    while(temp!=NULL){
        if(temp->data==u1){
            temp->data=u2;
        }
        temp=temp->next;
    }
    printf("after updation\n");
    temp=head;
    while(temp!=NULL){
        printf("%d\t",temp->data);
        temp=temp->next;
    }

    //to find trhe max in the linklist
    temp=head;
    int max=head->data;
    while(temp!=NULL){
        int a=temp->data;
        if(max<a){
            max=a;
        }
        temp=temp->next;
    }
    printf("\n");
    printf("%d\n",max);

}