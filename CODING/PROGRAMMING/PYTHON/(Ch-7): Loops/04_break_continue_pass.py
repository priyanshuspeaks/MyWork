# 🔹 break → Stops the loop completely
for i in range(1, 6):
    if i == 3:
        break
    print("Break:", i)

# Output:
# 1
# 2


# 🔹 continue → Skips current iteration and moves to next
for i in range(1, 6):
    if i == 3:
        continue
    print("Continue:", i)

# Output:
# 1
# 2
# 4
# 5


# 🔹 pass = "I’ll write code here later"
# pass → Does nothing (placeholder) so that no error occur if left empty

for i in range(25):
    pass          # baad m ispe aunga, abhi kuch nhi likha (You can't left it empty as it will through error so use pass)


for i in range(1, 4):
    if i == 2:
        pass   # will do nothing
    print("Pass:", i)

# Output:
# 1
# 2
# 3