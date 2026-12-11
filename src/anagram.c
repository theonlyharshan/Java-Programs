#include<stdio.h>
#include<string.h>

int main(){
    char arr[10]="hello";
    int count=0;
    char arr1[10]="ehllo";
    int freq[26]={0};
    for(int i=0;i<5;i++){
        freq[arr[i]-'a']++;
    }
    for(int i=0;i<5;i++){
        freq[arr1[i]-'a']--;
    }
    for(int i=0;i<26;i++){
        count+=freq[i];
    }
    if(strlen(arr)!=strlen(arr1)){
        printf("not anagram");
    }
    if(count==0){
        printf("anagrom");
    }
    //printf("%d",strlen(arr));

}