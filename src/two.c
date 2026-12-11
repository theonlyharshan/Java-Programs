#include<stdio.h>
int main(){
    int arr[5]={2,4,6,8,10};
    int left=0;
    int right =4;
    int sum=0;
    int tar=8;
    for(int i=0;i<5;i++){
        sum=arr[left]+arr[right];
        if(sum<tar){
            left++;
        }
        else if(sum>tar){
            right--;
        }
        else if(sum==tar){
            printf("the num is %d %d",arr[left],arr[right]);
            printf("\n");
        }
    }
}