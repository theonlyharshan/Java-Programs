n=int(input("Enter the number of processes: "))
p=[]
for i in range(n):
    pid=int(input("Enter process id: "))
    at=int(input("Enter arrival time: "))
    bt=int(input("Enter burst time: "))
    p.append([pid,at,bt])
ct=0
completed=[]
result=[]
while len(completed)<n:
    ready=[x for x in p if x[1]<=ct and x[0] not in completed]
    if not ready:
        ct+=1
        continue
    x=min(ready,key=lambda x:x[2])
    pid,at,bt=x
    ct+=bt
    tat=ct-at
    wt=tat-bt
    result.append([pid,at,bt,ct,tat,wt])
    completed.append(pid)
print("\nPID\tAT\tBT\tCT\tTAT\tWT")
for x in result:
    print(*x,sep="\t")    