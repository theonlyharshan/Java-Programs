#include<stdio.h>
#include<stdlib.h>
#include <string.h>
void anogram(){
    char arr1[6]="strin";
    char arr2[6]="nirts";

    int freq[26]={0};

    if (strlen(arr1)!=strlen(arr2)){
        printf("not ana anagram--");
    }

    for(int i=0;i<strlen(arr1);i++){
        freq[arr1[i]-'a']++;
    }

    for(int i=0;i<strlen(arr2);i++){
        freq[arr2[i]-'a']--;
    }
    int count=0;
    for(int i=0;i<26;i++){
        if(freq[i]==0){
            count+=1;
        }
    }
    if(count==26){
        printf("it is anagram!!..");
    }
    else{
        printf("not an anagram--");
    }
}

int main(){
   anogram();
   return 0;
}