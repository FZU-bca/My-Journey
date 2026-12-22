import torch

X = torch.tensor([1.,2.,3.,4.,5.])
Y = torch.tensor([5.,8.,11.,14.,17.])

w=torch.tensor(1.0,requires_grad=True)
b=torch.tensor(0.0,requires_grad=True)

Y_pred = X * w + b

print(Y_pred)
print(Y)

print(w.grad)
print(b.grad)

lr = 0.07

for epoch in range(1000):
    Y_pred=X * w + b

    loss = torch.mean((Y_pred - Y)**2)

    loss.backward()

    with torch.no_grad():
        w -= lr * w.grad
        b -= lr * b.grad

    w.grad.zero_()
    b.grad.zero_()

print("Final w: ", w.item())
print("Final b: ", b.item())