#include<stdio.h>
#include <string.h>
char stack[100];

int n=-1;

void push(char ch){
    stack[++n]=ch;
}

char pop()
{
    return stack[n--];
}

char peak(){
    return stack[-1];
}

int main()
{
    char ch[100];

    printf("Enter a string: ");
    scanf("%s", ch);

    for(int i = 0; ch[i] != '\0'; i++)
    {
        push(ch[i]);
    }

    

    if (n!=-1){
        char temp=pop();
        printf("poped element:%c",temp);
    }
    






}