#include<stdio.h>
int main(){
    int arr[10]={20,40,10,30,50};
    int min=arr[0];

    for(int i=0;i<5-1;i++){
        for(int j=1;j<5;j++){
            if(arr[j]<min){
                min =arr[j];
            }
            
        }

    }




    for(int i=0;i<5;i++){
        printf("%d",arr[i]);
    }
    
}