#include<stdio.h>

int main(){
    int n;
    scanf("%d",&n);
    int u,v;
    int m;
    scanf("%d",&m);

    int graph[n][n];
    int queue[n];
    int visited[n];

    for(int i=0;i<n;i++){
        visited[i]=0;
    }

    for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            graph[i][j]=0;
        }
    }

    for(int i=0;i<n;i++){
        scanf("%d %d",&u,&v);

        graph[u][v]=1;
        graph[v][u]=1;
    }
    int front=0,rear=0;

    int start;
    scanf("%d",&start);
    
    queue[rear++]=start;
    visited[start]=1;

    while(front<rear){

        int current=queue[front++];
        printf("%d\n",current);

        for(int i=0;i<n;i++){
            if(graph[current][i]==1&&visited[i]==0){

                queue[rear++]=i;
                visited[i]=1;
            }
        }
    }





}