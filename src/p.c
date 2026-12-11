#include<stdio.h>
#include<string.h>
int main(){
    char str[10]="maaaam";

    int left=0;
    int right=strlen(str)-1;

    int mid=(left+right)/2;
    int count=0;
    for(int i=left;i<mid;i++){
        if(str[left]==str[right]){
            count++;
        }
        left++;
        right--;
    }

    if(count==mid){
        printf("pallindrome");
    }
    else{
        printf("not pallindrome");
    }

}