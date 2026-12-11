#include <stdio.h>

void sum()
{
    int arr[8] = {2, 7, 11, 15, 18, 24,40,50};
    int left=0;
    int right=7;
    int target=24;
    int mid;
    while (left<=right){
        mid=(left+right)/2;

        if(arr[mid]==target){
            printf("found");
            return ;
        }

        else if(arr[mid]<target){
            left=mid;
        }
        else if(arr[mid]>target){
            right=mid;
        }
        

    }
    
}

int main()
{
    sum();
    return 0;
}