# Revision: (count, index, len, in, not in), (slicing, concatination, unpacking, start unpacking)

t = (10, 20, 30, 20, 40)

# 1️⃣ count() → Count occurrences
print(t.count(20))        # 2

# 2️⃣ index() → Find index
print(t.index(30))        # 2

# 3️⃣ len() → Length
print(len(t))             # 5

# 4️⃣ Membership
print(20 in t)            # True
print(100 not in t)       # True

# 5️⃣ Slicing
print(t[1:4])             # (20, 30, 20)
print(t[::-1])            # Reverse

# 6️⃣ Concatenation
t2 = (50, 60)
print(t + t2)             # (10, 20, 30, 20, 40, 50, 60)

# 7️⃣ Looping
for item in t:
    print(item)

# 8️⃣ Unpacking (Very Important 🔥)
a, b, c = (1, 2, 3)
print(a, b, c)

# 9️⃣ Star Unpacking
x, *middle, y = (1, 2, 3, 4, 5)
print(x)        # 1
print(middle)   # [2, 3, 4]
print(y)        # 5
