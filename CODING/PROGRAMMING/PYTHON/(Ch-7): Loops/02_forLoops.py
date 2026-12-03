# Print numbers form 1 to 100

for i in range(1,101):      # start to end-1
    print(i)
    
    
# ⭐️for loops in List
lst = ["Hello", "Priyanshu", 0,1, False, True, None]

# ❌ Long method
# for i in range(0,len(lst)):   # or  range(len(lst))
#     print(lst[i])

# ✅ Quick and efficient
for i in lst:
    print(i)
    
# ⭐️for loops in Tuple
tp = (100,999, "Magic", "Monkey", True)
for i in tp:
    print(i)
    
# ⭐️ for loop in string
s = "Priyanshu"
for i in s:
    print(i)
    
# ⭐️⭐️ Jumping for loop
for i in range(0,51,5):
    print(i)


# ⭐️⭐️for loop in dictionary

# ✨=> for keys:
# If you use a basic for loop, Python assumes you only want the keys.
user = {"name": "Alice", "age": 25, "city": "Delhi"}

for key in user:
    print(key)

# Output:
# name
# age
# city

# ✨=> for values:
for value in user.values():
    print(value)

# Output:
# Alice
# 25
# Delhi

# ✨=> for key,value pair:
for k, v in user.items():
    print(f"The {k} is {v}")

# Output:
# The name is Alice
# The age is 25
# The city is Delhi

    
