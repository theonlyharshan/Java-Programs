def first_fit(blocks, processes):
    allocation = [-1] * len(processes)

    for i in range(len(processes)):
        for j in range(len(blocks)):
            if blocks[j] >= processes[i]:
                allocation[i] = j
                blocks[j] -= processes[i]
                break

    return allocation


def best_fit(blocks, processes):
    allocation = [-1] * len(processes)

    for i in range(len(processes)):
        best = -1

        for j in range(len(blocks)):
            if blocks[j] >= processes[i]:
                if best == -1 or blocks[j] < blocks[best]:
                    best = j

        if best != -1:
            allocation[i] = best
            blocks[best] -= processes[i]

    return allocation


def worst_fit(blocks, processes):
    allocation = [-1] * len(processes)

    for i in range(len(processes)):
        worst = -1

        for j in range(len(blocks)):
            if blocks[j] >= processes[i]:
                if worst == -1 or blocks[j] > blocks[worst]:
                    worst = j

        if worst != -1:
            allocation[i] = worst
            blocks[worst] -= processes[i]

    return allocation


# Input
blocks = list(map(int, input("Enter memory blocks: ").split()))
processes = list(map(int, input("Enter process sizes: ").split()))

print("\n1. First Fit")
print("2. Best Fit")
print("3. Worst Fit")

choice = int(input("Enter your choice: "))

# Switching case
match choice:
    case 1:
        result = first_fit(blocks.copy(), processes)
        method = "First Fit"

    case 2:
        result = best_fit(blocks.copy(), processes)
        method = "Best Fit"

    case 3:
        result = worst_fit(blocks.copy(), processes)
        method = "Worst Fit"

    case _:
        print("Invalid choice")
        exit()

print("\n", method)
print("Process\tProcess Size\tBlock")

for i in range(len(processes)):
    if result[i] != -1:
        print(i + 1, "\t", processes[i], "\t\t", result[i] + 1)
    else:
        print(i + 1, "\t", processes[i], "\t\tNot Allocated")