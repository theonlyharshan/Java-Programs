#include<stdio.h>
#include<ctype.h>

char stack[100];
int top=-1;

void push(char ch){
    stack[++top]=ch;
}

char pop(){
    return stack[top--];
}

int precedence(char ch){
    if(ch=='^'){
        return 3;
    }
    else if(ch=='*' ||ch=='/' || ch=='%'){
        return 2;
    }
    else if(ch=='+' || ch=='-'){
        return 1;
    }
    else{
        return 0;
    }
}

int main(){
    char infix[100],postfix[100];
    int j=0;
    scanf("%s",infix);

    for(int i=0;infix[i]!='\0';i++){
        char ch=infix[i];
        if(isalnum(ch)){
            postfix[j++]=ch;
        }

        else if(ch=='('){
            push(ch);
        }

        else if(ch==')'){
            while(top!=-1 && stack[top]!='('){
                postfix[j++]=pop();
            }
            pop();
        }

        else{
            while(top!=-1 && stack[top]!='(' && (precedence(stack[top])>precedence(ch) || (precedence(stack[top])==precedence(ch) && ch!='^'))){
                postfix[j++]=pop();
            }

            push(ch);
        }


    }
    while(top!=-1){
        postfix[j++]=pop();
    }

    for(int i=0;postfix[i]!='\0';i++){
        printf("%c",postfix[i]);
    }
}