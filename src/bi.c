#include<stdio.h>
int main(){
    int arr[10]={1,3,5,7,9,11,13};
    int low=0;
    int high=7;
    int mid;
    int target=11;
    for(int i=0;i<7;i++){
        mid=(low+high)/2;
        if(arr[mid]>target){
            high=mid;
        }
        else if(arr[mid]<target){

            low=mid;        
        }
        else{
            printf("the target value is found at index %d",mid);
            break;
        }
    }
}
