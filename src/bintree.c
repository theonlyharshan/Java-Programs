#include<stdio.h>

int tree[100];
void insert(int value){
    int i=0;
    while(tree[i]!=-1){
        if(value<tree[i]){
            i=2*i+1;
        }
        else{
            i=2*i+2;
        }
    }
    tree[i]=value;


}

void inorder(int i,int n){
    if(i>=n || tree[i]==-1){
        return;
    }

    inorder(2*i+1,n);
    printf("%d ",tree[i]);
    inorder(2*i+2,n);
}

int count(){
    int count=0;
    for(int i=0;i<100;i++){
        if(tree[i]!=-1){
            if(tree[2*i+1]==-1 && tree[2*i+2]==-1){
                count+=1;
            }
        }
    }
    return count;

}

int main(){
    int n;
    int value;
    scanf("%d",&n);

    
    for(int i=0;i<100;i++){
        tree[i]=-1;
    }

    for(int i=0;i<n;i++){
        scanf("%d",&value);
        insert(value);

    }

    inorder(0,100);
    
    printf("%d",count());
    
}