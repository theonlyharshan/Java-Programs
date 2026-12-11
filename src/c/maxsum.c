#include<stdio.h>
int main(){
    int arr[10]={20,10,30,50,40};
    int n=5;
    int temp;
    for(int i=0;i<n-1;i++){
        for(int j=i;j<n-i-1;j++){
            if(arr[j+1]<arr[j]){
                temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
            }
        }
    }

    for(int i=0;i<n;i++){
        printf("%d\t",arr[i]);
    }
    int sum=0;
    int left=0;
    int right=n=1;
    int target=30;
    for(int i=0;i<n;i++){
        sum=arr[left]+arr[right];
        if(sum<target){
            left++;
        }
        if(sum>target){
            right--;
        }
        if(sum==target){
            printf("%d %d are the numbers",arr[left],arr[right]);
        }
    }
    

    //prefixsum
    /*int arr1[10];

    arr1[0] = 0;

    for(int i = 0; i < n; i++) {
     arr1[i + 1] = arr[i] + arr1[i];
    }

    for(int i = 0; i <= n; i++) {
      printf("%d ", arr1[i]);
    }*/
    


   // binary searc
    int low = 0;
    int high = n - 1;
    int mid;
    

    while(low <= high) {
       mid = (low + high) / 2;

       if(arr[mid] < target) {

        low = mid + 1;
       }
       else if(arr[mid] > target) {

        high = mid - 1;
       }
       else {

        printf("%d found", target);
        break;
     }
    }


}