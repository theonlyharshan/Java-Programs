#include<stdio.h>
struct array{
    int l;
    int r;
};
int main(){
    int n;
    scanf("%d",&n);
    int arr[n];

    int m;
    scanf("%d",&m);
    
    int left=0;
    int right=n-1;

    for(int i = 0; i < n; i++) {
        scanf("%d", &arr[i]);
    }

    for(int i=0;i<n-1;i++){
        for(int j=0;j<n-i-1;j++){
            if(arr[j]>arr[j+1]){
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
            }
        }
    }
    int a=0;
    struct array arr1[50];
    while(left<right){
        int sum=arr[left]+arr[right];
        if(sum==m){

            printf("%d %d",arr[left],arr[right]);
            arr1[a].r=arr[right];
            arr1[a].l=arr[left];
            printf("\n");
            left++;
            right--;
            a++;
        }
        else if(sum<m){
            left++;
        }
        else if(sum>m){
            right--;
        }
        else{
            continue;
        }
    }
    printf("\n");
    for(int i=a-1;i>=0;i--){
        printf("%d %d\n",arr1[i].r,arr1[i].l);
    }


}