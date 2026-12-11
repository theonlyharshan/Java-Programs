
#include <stdio.h>
#include <string.h>

#define MAX 100

char stack[MAX];
int top = -1;


void push(char ch)
{   
    if (top == MAX - 1)
    {
        printf("Stack Overflow\n");
        return;
    }
    stack[++top] = ch;
}


char pop()
{
    if (top == -1)
        return '\0';

    return stack[top--];
}


int match(char open, char close)
{
    if ((open == '(' && close == ')') ||
        (open == '{' && close == '}') ||
        (open == '[' && close == ']'))
        return 1;

    return 0;
}

int main()
{
    char exp[100];

    printf("Enter the expression: ");
    scanf("%s", exp);

    for (int i = 0; i < strlen(exp); i++)
    {
        char ch = exp[i];

        if (ch == '(' || ch == '{' || ch == '[')
        {
            push(ch);
        }
        else if (ch == ')' || ch == '}' || ch == ']')
        {
            char temp = pop();

            if (temp == '\0' || !match(temp, ch))
            {
                printf("Parentheses are NOT Balanced\n");
                return 0;
            }
        }
    }

    if (top == -1)
        printf("Parentheses are Balanced\n");
    else
        printf("Parentheses are NOT Balanced\n");

    return 0;
}