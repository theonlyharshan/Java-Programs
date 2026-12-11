#include<stdio.h>
#include<math.h>

int main(){
    int n;
    scanf("%d",&n);

    int tree[n];
    for(int i=0;i<n;i++){
        scanf("%d",&tree[i]);
    }

    int node=1;
    int level=0;

    while(node<=n){
        level++;
        node=node*2;
    }

    for(int i=0;i<level;i++){
        int sum=0;
        for(int j=pow(2,i)-1;j<=pow(2,i+1)-2;j++){
            sum+=tree[j];
        }
        printf("the sum of level %d is : %d\n",i,sum);

    }
    


}