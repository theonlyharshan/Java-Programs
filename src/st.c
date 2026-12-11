#include<stdio.h>
#include<string.h>
#include<stdlib.h>
int stack[10];
int top=-1;

void push(char ch){
    if(top==4){
        printf("overflow");
    }
    else{
        top++;
        stack[top]=ch;
    }
}
int C;

char pop(){
    C=1;
    if(top==-1){
        printf("underflow");
        return '\0';
        
    }
    else{
        return stack[top--];
    }
}

int main(){

    char str[10]="{([)}";

    for(int i=0;i<strlen(str);i++){

        if(str[i]=='{' || str[i]=='(' || str[i]=='['){
            push(str[i]);
        }

        if(str[i]=='}' || str[i]==')' || str[i]==']'){
            char c=pop();
            if (C==0){
                printf("error");
                
            }
            else if(str[i]=='}' && c!='{'){
                printf("error");
            }
            else if(str[i]==')' && c!='('){
                printf("error");
            }
            else if(str[i]==']' && c!='['){
                printf("error");
            }


        }
    }

    if(top == -1) {
        printf("perfect");
    }
    else {
      printf("error");
    }

}