#include<stdio.h>
int main(){
    int n;
    scanf("%d",&n);
    int arr[n];
    for(int i=0;i<n;i++){
        scanf("%d",&arr[i]);
    }
    int count=0;
    int m;
    scanf("%d",&m);
    int arr1[m];
    for(int i=0;i<m;i++){
        scanf("%d",&arr1[i]);
    }

    for(int i=0;i<m;i++){
        count=0;
        for(int j=0;j<n;j++){
            if(arr1[i]==arr[j]){
                printf("%d at index %d\n",arr1[i],j);
                count=1;
                break;

            }
            
        }
        if(count==0){
            printf("not fount");
            count=1;
        }
        
    }

}