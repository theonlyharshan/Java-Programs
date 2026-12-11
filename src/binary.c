#include<stdio.h>
int main(){
    int arr[6]={2,3,4,5,6,20};
    int low=0;
    int high=5;
    int mid=0;
    int tar=6;
    for(int i=0;i<6;i++){
        mid=(low+high)/2;
        if(arr[mid]==tar){
            printf("found");
            break;
        }
        else if(arr[mid]<tar){
            low=mid;
        }
        else if(arr[mid]>tar){
            high=mid;
        }

    }
}