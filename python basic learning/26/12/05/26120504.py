nums=[5,3,6,1,12]
original=3
num=set(nums)
boolean=True
while boolean==True:
    if original in num:
        original=2*original
    else:
        boolean=False
print(original)