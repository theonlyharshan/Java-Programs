#include<stdio.h>
int main(){
    int date[10];
    int month[10];
    int year[10];

    int n;
    scanf("%d",&n);
    for(int i=0;i<n;i++){
        scanf("%d %d %d",&date[i],&month[i],&year[i]);
    }


    
    

    for(int i=0;i<n-1;i++){
        for(int j=0;j<n-i-1;j++){
            if(year[j]>year[j+1]){
                int temp=year[j];
                year[j]=year[j+1];
                year[j+1]=temp;
            }
        }
        
    }

    


    for(int i=0;i<n;i++){
        printf("%d %d %d\n",date[i],month[i],year[i]);
    }
}