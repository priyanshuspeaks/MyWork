# Write a program to greet all the person names stored in a list ‘l’ and which starts with S.
# l = ["Harry", "Soham", "Sachin", "Rahul"]

l = ["Harry", "Soham", "Sachin", "Rahul"]

# M-1:

# for i in l:
#     if(i[0]=='S'):
#         print(f"Hello, {i}!")

# M-2:

for i in l:
    if(i.startswith("S")):
        print(f"Hello, {i}!")
        