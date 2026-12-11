#include<stdio.h>
#include<string.h>

int main(){
    char str[30]="string";
    char str1[30]="gnrets";

    int f[26]={0};
    int count=0;
    if(strlen(str)!=strlen(str1)){
        printf("not an anagram");
    }
    for(int i=0;i<strlen(str);i++){
        f[str[i]-'a']++;
    }

    for(int i=0;i<strlen(str1);i++){
        f[str1[i]-'a']--;
    }

    for(int i=0;i<26;i++){
        if (f[i]==0){
            count+=1;
        }
    }

    if(count==26){
        printf("it is anagram");
    }
    else{
        printf("not");
    }
}
