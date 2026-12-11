#include<stdio.h>
#include<string.h>
int stack[10];
int top=-1;

void push(int ch){
    stack[++top]=ch;
}

int pop(){
    return stack[top--];

}
int main(){
    char str[10];
    scanf("%s",str);
    int flag=0;
    for(int i=0;str[i]!='\0';i++){
        char ch=str[i];

        if(ch=='[' || ch=='(' ||ch=='{'){
            push(ch);
        }
        else if(ch==')' || ch=='}' ||ch==']'){
            if(top==-1){
                printf("not balanced");
                flag=1;
                break;
            }
            int temp=pop();

            if((ch==')' &&temp!='(') || (ch=='}' && temp!='{') || (ch==']' && temp!='[')){

                printf("not balanced");
                flag=1;

                break;

            }
           
        }
    }
    if(flag==0){
        if(top!=-1){

            printf("not balanced");
        }
        else{
            printf("balanced");
        }

    }
    
}