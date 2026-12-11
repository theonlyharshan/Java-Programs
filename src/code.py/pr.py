n=int(input("enter the number of process:"))

data=[]

for i in range(n):
    bt=int(input(f"bt for prc num{i+1}:"))
    at=int(input(f"at for prc num{i+1}:"))
    data.append([i+1,at,bt])

data.sort(key=lambda x:x[1])

time=0
ct=[0]*n
wt=[0]*n
tat=[0]*n

for x in data:
    i,at,bt=x
    time=max(time,at)
    time+=bt
    ct[i-1]=time
    tat[i-1]=ct[i-1]-at
    wt[i-1]=tat[i-1]-bt 

for i in range(n):
    print(data[i][0],"\t",data[i][2],"\t",wt[i],"\t",tat[i])
    
