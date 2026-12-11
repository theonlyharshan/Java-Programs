#include<stdio.h>

int main(){
    int table[13];
    int n;
    scanf("%d",&n);
    for(int i=0;i<13;i++){
        table[i]=-1;
    }

    int arr[n];
    for(int i=0;i<n;i++){
        scanf("%d",&arr[i]);
    }

    for(int i=0;i<n;i++){
        int key=arr[i];
        int index=key%13;
        int j=1;
        int flag=1;
        while(table[index]!=-1){
            if(flag==1){
                printf("the element is %d",key);
                flag++;
            }
            index=(key%13+j*j)%13;
            j++;
        }

        table[index]=key;
    }

    for(int i=0;i<13;i++){
        printf("%d : %d\n",i,table[i]);
    }


}