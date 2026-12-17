import torch
import time
X = torch.randn(5, 3, device="cuda")
W = torch.randn(3, 6, device="cuda")

Y = X @ W
print(Y)
print(Y.shape)
print(Y.device)

n=4096
for device in ["cpu", "cuda"]:
    X = torch.randn(n, n, device=device)
    W = torch.randn(n, n, device=device)

    Y = X @ W

    if device == "cuda":
        torch.cuda.synchronize()

    start = time.perf_counter()

    Y= X @ W
    if device == "cuda":
        torch.cuda.synchronize()

    end = time.perf_counter()
    print(device, (end - start)*1000, "ms")