#include<stdio.h>
int main(){
    int n;
    scanf("%d",&n);

    int arr[n];
    for(int i=0;i<n;i++){
        scanf("%d",&arr[i]);
    }
    int count=0;
    int c[n];
    for(int i=0;i<n-1;i++){
        int m=arr[i];
        count=0;
        for(int j=i+1;j<n;j++){
            if(arr[j]<m){
                count+=1;

            }
        }
        c[i]=count;


        
    }
    c[n-1]=0;

    for(int i=0;i<n;i++){
        printf("%d",c[i]);
    }

    

}