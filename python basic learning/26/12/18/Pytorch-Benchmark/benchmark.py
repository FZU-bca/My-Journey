import sys
import torch
import numpy as np
import time
import statistics
import csv
print(sys.executable)
print(torch.__version__)
print(np.__version__)
print(torch.cuda.is_available())
print(torch.cuda.get_device_name(0))
all_results=[]
for n in[32,128,256,512,1024,2048,4096]:
    results={}
    print(f"Matrix size:{n}*{n}")

    for device in ["cpu","cuda"]:

        X = torch.randn(n,n,device=device)
        M = torch.randn(n,n,device=device)

        for _ in range(3):
            Y = X @ M
        if device == "cuda":
            torch.cuda.synchronize()

        times = []

        for _ in range(10):
            start = time.perf_counter()

            Y= X @ M

            if device == "cuda":
                torch.cuda.synchronize()

            end = time.perf_counter()

            times.append((end - start)*1000)

        results[device]=statistics.median(times)
    speedup = results["cpu"]/results["cuda"]
    all_results.append([n,results["cpu"],results["cuda"],speedup])
    print(f"CPU: {results['cpu']:.4f}ms")
    print(f"GPU: {results['cuda']:.4f}ms")
    print(f"Speedup: {speedup:.2f}x")
    print("------------------------------")

with open("results.csv","w",newline="") as file:
    writer = csv.writer(file)
    writer.writerow(["Size","CPU_ms","GPU_ms","Speedup"])
    writer.writerows(all_results)