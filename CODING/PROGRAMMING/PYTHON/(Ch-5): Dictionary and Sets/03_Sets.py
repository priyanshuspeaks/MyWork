# ✨sets is a collection of non-repetitive elemnts
# Also reprented as {} but sets only contains values (unique elements)
# Mutable, Unordered (random order) and Unindexed (can't excess elemnt through index)
# There is no way to change items in sets

# ✨Repeated elemnts are removed if it contains.
# ✨Original ordered is not maintained.

# Set removes duplicates based on:
# 	1.	Equality (==)
# 	2.	Hash value

# NOTE: Two or more values can be same in python irrespective of its datatype
#eg: 
ss = {1,True,1.0,"1"} # True==1 ✅, 1.0 == 1 ✅, 1!="1" (as string can't be compared with int as string don't have a mathematical value for comparison)
print(ss)

# NOTE : Empty set is declared like this:
s = set()
# s = {}   # ✨It is an empty dictionary
print(type(s))

st = {1,1,7,7,7,3,44,33,56, "Priyanshu", True}
# NOTE : Here True is not shown in the set as True -> 1

print(st) # Repeated elemnts are removed  


# NOTE: ❌ You cannot directly replace or update a specific element in a set.
# Bcz: Sets are unordered, No indexing, No positions
# ✅ How To “Replace” an Element in a Set:

s1 = {10, 20, 30}

s1.remove(20)
s1.add(200)

print(s1)

# 🔥 Shortcut (Common Trick)
# s = {10, 20, 30}

# if 20 in s:
#     s.remove(20)
#     s.add(200)


