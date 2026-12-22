import torch
from matplotlib import pyplot as plt

X = torch.tensor([1.,2.,3.,4.,5.])
Y = torch.tensor([1.4,2.6,3.1,4.4,5.9])

learning_rates = [0.001,0.01,0.05,0.08,0.085]

for lr in learning_rates:
    W = torch.tensor(1.0,requires_grad=True)
    b = torch.tensor(0.0,requires_grad=True)
    Loss_history = []
    for epoch in range(100):
        Y_pred = W * X + b
        Loss = torch.mean((Y_pred - Y)**2)
        Loss_history.append(Loss.item())
        Loss.backward()

        with torch.no_grad():
            W -= lr * W.grad
            b -= lr * b.grad

        W.grad.zero_()
        b.grad.zero_()

    plt.plot(Loss_history, label=f"Lr={lr}")

    with torch.no_grad():
        final_pred = W * X + b
        final_loss = torch.mean((final_pred - Y)**2)

    Loss_history.append(final_loss.item())

    print(f"lr={lr}")
    print(f"W={W.item():.6f}")
    print(f"b={b.item():.6f}")
    print(f"Loss={final_loss.item():.6f}")

plt.yscale('log')
plt.grid(True)
plt.legend()
plt.xlabel("Parameter Updates")
plt.ylabel("Loss")
plt.title("Training Loss Curve")

plt.show()

