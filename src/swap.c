#include<stdio.h>
void swap(){
    int arr[5]={2,3,1,6,5};
    int n=5;
    int temp;
    for(int i=0;i<n-1;i++){
        for(int j=0;j<n-1-i;j++){
            if(arr[j]>arr[j+1]){
                temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
            }
        }

    }

    for(int i=0;i<5;i++){
        printf("%d\t",arr[i]);
    }
}

int main(){
    swap();
    return 0;
}