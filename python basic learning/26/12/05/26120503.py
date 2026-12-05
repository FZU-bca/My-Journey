n=int(input())
initial_num=n
reserved_num=0
reserved_num2=0
while n>0:
    i=n%10
    n=n//10
    reserved_num=reserved_num*10+i
print(reserved_num)
while reserved_num>0:
    i=reserved_num%10
    reserved_num=reserved_num//10
    reserved_num2=reserved_num2*10+i
print(reserved_num2)
if reserved_num2==initial_num:
    print(True)
else:
    print(False)