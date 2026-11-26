import matplotlib.pyplot as plt

# Read the output of KnapsackRuntimeExperiment.java
items, greedy, dynamic = [], [], []
with open("results.tsv") as f:
    next(f)  # skip header
    for line in f:
        parts = line.split()
        items.append(int(parts[0]))
        greedy.append(float(parts[1]))
        dynamic.append(float(parts[2]))

plt.plot(items, greedy, marker="o", label="Greedy")
plt.plot(items, dynamic, marker="o", label="Dynamic Programming")
plt.xscale("log")
plt.yscale("log")
plt.xlabel("Number of items (log scale)")
plt.ylabel("Average runtime in ms (log scale)")
plt.title("0-1 Knapsack: Average Runtime vs. Number of Items")
plt.legend()
plt.grid(True, alpha=0.3)
plt.savefig("runtime_chart.png", dpi=150)
plt.show()