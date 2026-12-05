def get_sum_of_squares(n):
    total=0
    while n>0:
        digit=n%10
        total+=digit*digit
        n=n//10
    return total

n=int(input())
seen=set()
while n!=1 and n not in seen:
    seen.add(n)
    n=get_sum_of_squares(n)
if n==1:
    print(True)
else:
    print(False)