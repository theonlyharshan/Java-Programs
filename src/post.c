#include<stdio.h>
int stack[10];

int precednce(char c){
    if(ch=='^'){
        return 3;
    }
    else if(ch=='*'|| ch=='/'|| ch=='%'){
        return 2;
    }
    else{
        return 1;
    }
}

int main(){
    char str[10]="A+B*(C-D)/E";

    for(int i=0;i<strlen(str);i++){
        if(str[i]=='^'|| str[i]=='*' ||)
    }
}