# Sample sets
s1 = {1, 2, 3, 4}
s2 = {3, 4, 5, 6}

# 1️⃣ Add elements
s1.add(10)              # Add single element
s1.update([20, 30])     # Add multiple elements
# s1.update(s2)         # all elements of s2 get updated into s1

# 2️⃣ Remove elements
s1.remove(2)            # Removes element (Error if not present)
s1.discard(100)         # Removes element (No error if not present)
removed = s1.pop()      # Removes 👀random element and returns it
# s1.clear()            # Remove all elements

# 3️⃣ Union (combine sets)
print(s1.union(s2))     # OR
print(s1 | s2)

# 4️⃣ Intersection (common elements)
print(s1.intersection(s2))  # OR
print(s1 & s2)

# 5️⃣ Difference
print(s1.difference(s2))    # OR
print(s1 - s2)

# 6️⃣ Symmetric Difference (not common)
print(s1.symmetric_difference(s2))  # OR
print(s1 ^ s2)

# 7️⃣ Subset & Superset
print(s1.issubset(s2))
print(s1.issuperset(s2))

# 8️⃣ Membership
print(3 in s1)
print(100 not in s1)

print("New updated s1:",s1)

# 9️⃣ Length
print(len(s1))

# 🔟 Copy
new_set = s1.copy()