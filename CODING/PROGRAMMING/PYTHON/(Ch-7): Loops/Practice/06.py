# Write a program to print the following star pattern.
#   *
#  ***
# ***** for n = 3

n = int(input("Enter a odd number: "))

for i in range(1,n+1):
    for j in range(n-i):
        print(" ", end="")
    for k in range(2*i-1):
        print("*", end="")
    print()