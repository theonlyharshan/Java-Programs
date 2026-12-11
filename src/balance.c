#include<stdio.h>
#include<stdlib.h>
#include<string.h>
int top=-1;
char stack[100];
void push(char c){
    if(top==100){
        printf("overflow");
    }
    else{
        top++;
        stack[top]=c;
    }
}
char pop(){
    char a=stack[top];
    top--;
    return a;

}



void balance(){
    char arr[100]="{A+[B*(C-D)}";
    
    for(int i=0;i<strlen(arr);i++){
        if(arr[i]=='('||arr[i]=='['||arr[i]=='{'){
            push(arr[i]);
        }
    }

    for(int i=0;i<strlen(arr);i++){
        if(arr[i]==')'||arr[i]==']'||arr[i]=='}'){
            if(arr[i]==')'){
                char b=pop();
                if(b=='('){
                    continue;
                }
                else{
                    printf("not balanced");
                }
            }
            else if(arr[i]==']'){
                char b=pop();
                if(b=='['){
                    continue;
                }
                else{
                    printf("not balanced");
                }

            }

            else if(arr[i]=='}'){
                char b=pop();
                if(b=='{'){
                    continue;
                }
                else{
                    printf("not balanced");
                }

            }
            

        }
    }



    if(top==-1){
        printf("balanced");
    }
    else{
        printf("not balanced");
    }

}

int main(){
    balance();
    return 0;
}