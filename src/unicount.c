#include<stdio.h>
int main(){
    int n;
    scanf("%d",&n);

    int arr[n];
    for(int i=0;i<n;i++){
        scanf("%d",&arr[i]);
    }

    int count;
    int arr1[n];
    int k=0;
    for(int i=0;i<n;i++){
        int flag=1;
        for(int j=0;j<k;j++){
            if(arr[i]==arr1[j]){
                flag=0;
                break;
            }


        }
        
        if(flag==1){
            arr1[k]=arr[i];
            k++;
        }

    }
    for(int i=0;i<k;i++){
        printf("%d",arr1[i]);
    }



    for(int i=0;i<k;i++){
        count=0;
        for(int j=0;j<n;j++){
            if(arr1[i]==arr[j]){
                count++;
            }
        }
        printf("the cout of %d is : %d\n",arr1[i],count);
    }
}