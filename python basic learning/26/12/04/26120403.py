nums = [2, 7, 11, 15]
target = 9


for i in range(len(nums)):

    for j in range(i + 1, len(nums)):


        if nums[i] + nums[j] == target:
            print(f"找到了！下标是 {i} 和 {j}")
            print(f"因为 {nums[i]} + {nums[j]} = {target}")