n=int(input("Enter no. of process:"))
process=[]
for i in range(n):
    p,at,bt=input("Enter process ,Arr time,Bu time:").split()
    process.append([p,int(at),int(bt)])
time=0
tot_wt=0
tot_tat=0
tot_rt=0
gantt=[]
print("\n Process AT BT CT WT TAT RT")
for p,at,bt in process:
    if time<at:
        time=at
    start=time
    time=time+bt
    ct=time
    tat=ct-at
    wt=tat-bt
    rt=start-at
    tot_tat+=tat
    tot_wt+=wt
    tot_rt+=rt
    gantt.append([p,start,ct])
    print(p,at,bt,ct,tat,wt,rt)
print("\n Gantt Chart:")
for p,start,end in gantt:
    print("|",p,end=" ")
print("|")
for p,start,end in gantt:
    print(start,end=" ")
print(gantt[-1][2])
print(f"Average turnarround time:",tot_tat/n)
print(f"Average wt :" ,tot_wt/n)
print(f"Avg rt:" ,tot_rt/n)
