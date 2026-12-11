#include <stdio.h>

#define max 100

char stack[max];
int top = -1;

char peek()
{
    if (top == -1)
    {
        printf("Stack is empty\n");
        return '\0';
    }
    return stack[top];
}

char pop()
{
    if (top == -1)
    {
        printf("Stack is empty\n");
        return '\0';
    }
    return stack[top--];
}

void push(char value)
{
    if (top == max - 1)
    {
        printf("Stack Overflow\n");
        return;
    }
    stack[++top] = value;
}

int isEmpty()
{
    return top == -1;
}

int isFull()
{
    return top == max - 1;
}

int main()
{
    int choice;
    char value[100];
    char ch;

    while (1)
    {
        printf("\nStack Operations:\n");
        printf("1. Push\n");
        printf("2. Pop\n");
        printf("3. Peek\n");
        printf("4. Check if Empty\n");
        printf("5. Check if Full\n");
        printf("6. View Stack\n");
        printf("7. Exit\n");

        printf("Enter your choice: ");
        scanf("%d", &choice);

        switch (choice)
        {
        case 1:
            printf("Enter string: ");
            scanf("%s", value);

            for (int i = 0; value[i] != '\0'; i++)
            {
                push(value[i]);
            }
            break;

        case 2:
            ch = pop();
            if (ch != '\0')
                printf("Popped value: %c\n", ch);
            break;

        case 3:
            ch = peek();
            if (ch != '\0')
                printf("Top value: %c\n", ch);
            break;

        case 4:
            if (isEmpty())
                printf("Stack is empty\n");
            else
                printf("Stack is not empty\n");
            break;

        case 5:
            if (isFull())
                printf("Stack is full\n");
            else
                printf("Stack is not full\n");
            break;

        case 6:
            printf("Stack elements: ");
            for (int i = top; i >= 0; i--)
            {
                printf("%c ", stack[i]);
            }
            printf("\n");
            break;

        case 7:
            return 0;

        default:
            printf("Invalid choice\n");
        }
    }

    return 0;
}