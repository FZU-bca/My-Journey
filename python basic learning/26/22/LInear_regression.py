import torch
from matplotlib import pyplot as plt

X = torch.tensor([1.,2.,3.,4.,5.])
Y = torch.tensor([5.,8.,11.,14.,17.])

w=torch.tensor(1.0,requires_grad=True)
b=torch.tensor(0.0,requires_grad=True)

Y_pred = X * w + b

print(Y_pred)
print(Y)

lr = 0.07

loss_history = []

for epoch in range(1000):
    Y_pred=X * w + b

    loss = torch.mean((Y_pred - Y)**2)
    loss_history.append(loss.item())

    loss.backward()

    with torch.no_grad():
        w -= lr * w.grad
        b -= lr * b.grad

    w.grad.zero_()
    b.grad.zero_()

with torch.no_grad():
    Final_pred = X * w + b
    Final_loss = torch.mean((Final_pred - Y)**2)

loss_history.append(Final_loss.item())

plt.yscale('log')
plt.grid(True)
plt.plot(loss_history)
plt.scatter(1000,Final_loss.item(),color="red")
plt.annotate(
    f"Final Loss: {Final_loss.item():.6f}",
    (1000,Final_loss.item()),
)
plt.xlabel("Parameter Updates")
plt.ylabel("Loss")
plt.title("Training Loss Curve")

print("Final w: ", w.item())
print("Final b: ", b.item())
print(len(loss_history))
print(loss_history[:5])
print(loss_history[-5:])

plt.show()