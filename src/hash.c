#include<stdio.h>
#include<string.h>

struct Fruit{
    char name[20];
    int score;

};
int main(){
    int n;
    scanf("%d",&n);

    struct Fruit fruits[n];
    for (int i = 0; i < n; i++) {
        scanf("%s %d", fruits[i].name, &fruits[i].score);
    }
    int found=0;
    char target[30];
    scanf("%s",target);

    for(int i=0;i<n;i++){
        if(strcmp(fruits[i].name,target)==0){
            found=1;
            break;
        }
    }

    if(found==0){
        printf("not found");
    }
    else{
        printf("founddddd!!!!!>....");
    }
}