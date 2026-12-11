void palindrom(){
    char arr[10]="malayalam";
    int low=0;
    int high=strlen(arr)-1;
    int count=((strlen(arr)/2))+1;
    int count1=0;
    for(int i=0;low<=high;i++){
        if(arr[low]==arr[high]){
            count1+=1;
        }
        low++;
        high--;
    }
    printf("%d\n",count);
    printf("%d",count1);
    if(count==count1){
        printf("it is pallindrom");
    }
    else{
        printf("not a pallindrom");
    }
}
int main(){
    palindrom();
    return 0;
}