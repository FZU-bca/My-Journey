
x=int(input("please input a number"))
if x<0 :
    print("False")
    exit()
if x==0 :
    print("True")
    exit()
ver=0
while ver<x :
    ver=ver*10+x%10
    x=x//10
i=0
if ver==x or ver//10==x:
    boolean=True
    while ver>=10:
        high=(ver//10)%10
        low=ver%10
        if high < low:
            boolean=True
        else:
            boolean=False
            break
        ver=ver//10
    print(boolean)
