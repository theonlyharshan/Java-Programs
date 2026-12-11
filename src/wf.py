def allocate (blocks,processes,mode):
    b=blocks.copy()
    result=[]
    for p in processes:
        choices=[i for i in range(len(b)) if b[i]>=p]
        if not choices:
            result.append("Not Allocated")
            continue
        if mode=="First-fit":
            j=choices[0]
        else:
            j=max(choices,key=lambda i:b[i])
            result.append(f"b{j+1}")
            b[j]-=p
    return result
blocks=[100, 500, 200, 300, 600]
processes=[212,417,112,426]
for mode in ["Worst-fit"]:
    print (mode,allocate (blocks,processes,mode))