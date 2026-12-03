

nums = [10, 20, 30, 40]
nums2 = [50, 60]

# 1️⃣ Add elements
nums.append(50)          # Add at end
nums.insert(1, 15)       # Insert at index
nums.extend(nums2)       # Add multiple elements  # [10, 20, 30, 40, 50]
# NOTE: 
# nums.append(nums2) gives you [10, 20, 30, [40, 50]]

# 2️⃣ Remove elements
nums.remove(20)          # Remove specific value
nums.pop()               # Remove last element
nums.pop(0)              # Remove by index
# nums.clear()           # Remove all elements
# NOTE: 
# pop() delete as well as returm the deleted value

# 3️⃣ Searching
nums.index(30)           # Find index of value
nums.count(10)           # Count occurrences

# 4️⃣ Sorting
nums.sort()              # Ascending sort
nums.sort(reverse=True)  # Descending sort

# 5️⃣ Reverse
nums.reverse()           # Reverse list

# 6️⃣ Copy
new_list = nums.copy()   # Copy list

# 7️⃣ Length (built-in)
len(nums)

# 8️⃣ Membership
10 in nums
100 not in nums

# 9️⃣ Slicing (very important)
nums[1:4]
nums[::-1]
# Example & explanation is given at the end..

# 🔟 Looping
for num in nums:
    print(num)
    
    
# NOTE: sum() gives sum of all elemnts
numbers = {10,20,30,40,50}  # works with tuple, set as well.
print(sum(numbers))  #150


# Slicing Examples -:

nums = [0, 1, 2, 3, 4, 5, 6, 7, 8, 9]

# Every 2nd element
nums[::2]    # [0, 2, 4, 6, 8]

# Every 3rd element
nums[::3]    # [0, 3, 6, 9]

# Start at 1, skip every 2nd
nums[1::2]   # [1, 3, 5, 7, 9]

# Reverse
nums[::-1]   # [9, 8, 7, 6, 5, 4, 3, 2, 1, 0]

# Reverse with step 2
nums[::-2]   # [9, 7, 5, 3, 1]