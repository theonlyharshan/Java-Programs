#include<stdio.h>
int main(){
    int n;
    scanf("%d",&n);
    int arr[n];
    for(int i=0;i<n;i++){
        scanf("%d",&arr[i]);
    }
    //60 50 40 30 20 10
    int odd[10];
    int even[10];
    int a1=0;
    int a2=0;
    for(int i=0;i<n;i++){
        if(i%2==0){
            odd[a1]=arr[i];
            a1+=1;

        }
        else{
            even[a2]=arr[i];
            a2+=1;
        }
        
    }

    for(int i=0;i<a1-1;i++){
        for(int j=0;j<a1-i-1;j++){
            if(odd[j]<odd[j+1]){
                int temp=odd[j];
                odd[j]=odd[j+1];
                odd[j+1]=temp;
            }
        }
    }

    for(int i=0;i<a2-1;i++){
        for(int j=0;j<a2-i-1;j++){
            if(even[j]>even[j+1]){
                int temp=even[j];
                even[j]=even[j+1];
                even[j+1]=temp;
            }
        }
    }

    for(int i=0;i<a1;i++){
        printf("%d %d ",odd[i],even[i]);
    }

}