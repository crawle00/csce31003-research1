import matplotlib.pyplot as plt

items, gap, optimal_rate = [], [], []
with open("quality.tsv") as f:
    next(f)
    for line in f:
        parts = line.split()
        items.append(int(parts[0]))
        gap.append(float(parts[1]))
        optimal_rate.append(float(parts[2]))

# avg optimality gap
plt.figure()
plt.plot(items, gap, marker="o")
plt.xlabel("Number of items")
plt.ylabel("Average optimality gap (%)")
plt.title("Greedy Optimality Gap vs. Number of Items")
plt.grid(True, alpha=0.3)
plt.savefig("gap_chart.png", dpi=150)

# greedy optimum frequency
plt.figure()
plt.plot(items, optimal_rate, marker="o")
plt.ylim(0, 100)
plt.xlabel("Number of items")
plt.ylabel("Trials where greedy was optimal (%)")
plt.title("Greedy Optimal Frequency vs. Number of Items")
plt.grid(True, alpha=0.3)
plt.savefig("optimal_rate_chart.png", dpi=150)

plt.show()
