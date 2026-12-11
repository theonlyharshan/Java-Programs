#include<stdio.h>
int main(){
    int arr[10]={20,40,10,30,50};
    

    for(int i=0;i<5-1;i++){
        int min=i;
        for(int j=i+1;j<5;j++){
           if(arr[j]<arr[min]){
            min=j;
           }
        }
        int temp=arr[i];
        arr[i]=arr[min];
        arr[min]=temp;
    }
    for(int i=0;i<5;i++){
        printf("%d ",arr[i]);
    }
    return 0;
}