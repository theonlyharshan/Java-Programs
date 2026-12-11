#include<stdio.h>
int main(){
    int arr[5]={10,20,30,40,50};
    int left=0;
    int right=5;
    int sum=30;
    for(int i=0;i<5;i++){
        if(arr[left]+arr[right]==sum){
            printf("the elements found %d %d",arr[left])
        }
    }
}