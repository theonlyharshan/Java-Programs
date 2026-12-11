#include<stdio.h>

int main(){
    int table[11];
    int n;
    scanf("%d",&n);

    int arr[n];
    for(int i=0;i<n;i++){
        scanf("%d",&arr[i]);
    }
    for(int i=0;i<11;i++){
        table[i]=-1;
    }

   

    for(int i=0;i<n;i++){
        int key=arr[i];
        int index=key%11;
        int h2=7-(key%7);
        int j=1;
        int flag=1;
        while(table[index]!=-1){
            if(flag==1){
                printf("collision in hashing element %d\n",key);
                flag++;
            }

            index=(key%11+j*h2)%11;
            j++;
            
        }
        table[index]=key;
    }
    
    for(int i=0;i<11;i++){
        if(table[i]!=-1){
            printf("arr[%d] : %d\n",i,table[i]);

        }
        
    }





}