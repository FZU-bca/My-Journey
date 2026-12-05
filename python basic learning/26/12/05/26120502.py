n=int(input())
i=1
num=set()
while i<n/2:
    if n%i==0:
        num.add(i)
    i=i+1
if len(num)==1:
    print(True)
else:
    print(False)