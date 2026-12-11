#include <stdio.h>
#define max 5

char stack[max];
int top = -1;

char peek() {
  if (top == -1) {
    printf("Stack is empty\n");
    return -1;
  }
  return stack[top];
}

char pop() {
  if (top == -1) {
    printf("Stack is empty\n");
    return -1;
  }
  return stack[top--];
}
char push(int value) {
  if (top == max - 1) {
    printf("Stack overflow\n");
    return -1;
  }
  stack[++top] = value;
  return 0;
}
char isEmpty() { return top == -1; }
char isFull() { return top == max - 1; }
int main() {
  int choice ;
  char value[100] ;
  while (1) {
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

    switch (choice) {
    case 1:
      printf("Enter value to push: ");
      scanf("%s", &value);
      push(value);
      break;
    case 2:
      value[100] = pop();
      if (value != -1) {
        printf("Popped value: %c\n", value);
      }
      break;
    case 3:
      value[100] = peek();
      if (value != -1) {
        printf("Top value: %c\n", value);
      }
      break;
    case 4:
      if (isEmpty()) {
        printf("Stack is empty\n");
      } else {
        printf("Stack is not empty\n");
      }
      break;
    case 5:
      if (isFull()) {
        printf("Stack is full\n");
      } else {
        printf("Stack is not full\n");
      }
      break;
    case 6:
      printf("Stack elements: ");
      for (int i = 0; i <= top; i++) {
        printf("%c ", stack[i]);
      }
      printf("\n");
      break;
    case 7:
      return 0;
    default:
      printf("Invalid choice, please try again.\n");
    }
  }
}