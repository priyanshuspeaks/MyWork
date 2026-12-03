# Write a program to print the following star pattern.
# * * *
# *   *    for n = 3
# * * *

n = int(input("Enter a odd number: "))

for i in range(n):
    for j in range(n):
        if(i==n//2 and j==n//2):
            print(" ", end="")
        else:
            print("*", end="")   
    print()