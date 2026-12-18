import csv
import matplotlib.pyplot as plt

sizes=[]
cpu_times=[]
gpu_times=[]
speedups=[]

with open("results.csv", "r", newline="") as file:
    reader = csv.reader(file)
    header=next(reader)

    for row in reader:
        sizes.append(int(row[0]))
        cpu_times.append(float(row[1]))
        gpu_times.append(float(row[2]))
        speedups.append(float(row[3]))
print(header)
print(sizes)
print(cpu_times)
print(gpu_times)
print(speedups)

plt.plot(sizes, speedups, marker="o")

plt.title("CPU vs GPU Benchmark")
plt.xlabel("Matrix Size")
plt.ylabel("Speedup")

plt.axhline(y=1, linestyle="--", color="r")
plt.grid(True)

plt.xscale("log",base=2)

plt.savefig("speedup.png", dpi=300, bbox_inches="tight")

plt.figure()

plt.plot(sizes, cpu_times, marker="o", label="CPU")
plt.plot(sizes, gpu_times, marker="o", label="GPU")

plt.title("CPU vs GPU Execution Time")
plt.xlabel("Matrix Size")
plt.ylabel("Time (ms)")

plt.xscale("log",base=2)
plt.yscale("log",base=2)

plt.legend()
plt.grid(True)

plt.savefig("execution.png", dpi=300, bbox_inches="tight")

plt.show()