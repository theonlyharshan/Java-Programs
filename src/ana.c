#include<stdio.h>
#include<string.h>
int main(){
    char str1[10], str2[10];
    int freq[26]={0};
    int count=0;
    scanf("%s",str1);
    scanf("%s",str2);
    
    if(strlen(str1)!=strlen(str2)){
        printf("the strings are not anagrams\n");
    }
    for(int i=0;str1[i]!='\0' ;i++){
        freq[str1[i]-'a']++;
        freq[str2[i]-'a']--;
    }
    for(int i=0;i<26;i++){
        if(freq[i]==0){
            count+=1;
        }
    }

    if(count==26){
        printf("the strings are anagrams\n");
    }
    else{
        printf("the strings are not anagrams\n");
    }
        
}