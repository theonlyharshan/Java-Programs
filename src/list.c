#include<stdio.h>
void list(){
    int arr[5]={1,2,3,4};
    int n=5;
    for(int i=5;i>2;i--){
        arr[i]=arr[i-1];
    }
    arr[2]=n;
    for(int i=0;i<n;i++){
        printf("%d",arr[i]);
    }
    //deletion of first element
    printf("\n");
    for(int i=0;i<4;i++){
        arr[i]=arr[i+1];
    }
    for(int i=0;i<n-1;i++){
        printf("%d",arr[i]);
    }
    //deletion at given pos
    printf("\n");
    n=4;
    for(int i=2;i<n;i++){
        arr[i]=arr[i+1];
    }

    for(int i=0;i<n-1;i++){
        printf("%d",arr[i]);
    }


}
int main(){
    list();
    return 0;
}