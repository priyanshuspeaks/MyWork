# ⭐️else will automatically executed as soon as for loop get exhausted

lst = [9,4,5,1]

for i in lst:
    print(i)

else:
    print("It's Done")
    
# => How it works:
# The code in the else block runs only if the loop finishes naturally (completes all its iterations).
# 1. Loop finishes normally: It goes through 9, 4, 5, 1, runs out of items, and then triggers the else.
# 2. Loop is interrupted: If you use a break statement inside the loop, Python skips the else block entirely.
