
#include<stdio.h>

void preorder(int tree[], int i, int n){
    if(i>=n){
        return;
    }

    printf("%d ",tree[i]);

    preorder(tree, 2*i+1, n);
    preorder(tree, 2*i+2, n);
}

int main(){

    int n;
    scanf("%d",&n);

    int tree[n];

    for(int i=0;i<n;i++){
        scanf("%d",&tree[i]);
    }

    int count=0;

    printf("Preorder traversal: ");
    preorder(tree, 0, n);

    for(int i=0;i<n;i++){
        if(2*i+1>=n && 2*i+2>=n){
            count++;
        }
    }

    printf("\nLeaf nodes count: %d",count);

    return 0;
}
