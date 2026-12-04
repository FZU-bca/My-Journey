n=int(input("Please enter a number which is positive"))
a=True
for i in [2,3,5]:
    while n%i==0:
        n=n//i
    if n==1:
        a=True
    else:
        a=False
print(a)
