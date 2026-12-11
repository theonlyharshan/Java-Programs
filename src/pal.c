#include<stdio.h>
#include<string.h>

int main(){
    char arr[20]="malaalam";
    int low=0;
    int count=(strlen(arr)/2)+1;
    int high=strlen(arr)-1;
    int count1=0;

    for(int i=0;low<=high;i++){
        if(arr[low]==arr[high]){
            count1+=1;
        }
        low++;
        high--;
    }
    if(strlen(arr)%2==0){
        count1+=1;
    }
    if(count==count1){
        printf(" the given string is pallindrome");
    }
    else{
        printf(" the given string is not a pallindrome");
    }
}
