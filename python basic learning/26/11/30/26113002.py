from python.Lib.test.test_inspect.test_inspect import revise

x=input("please input a number")
if x<0 :
    print("False")
if x==0 :
    print("True")
ver=0
while ver>x :
    ver=ver*10+x%10
    x=x//10
if x==ver or x==ver//10:
    print("True")
else :
    print("False")