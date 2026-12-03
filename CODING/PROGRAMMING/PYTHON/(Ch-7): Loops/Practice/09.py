# Write a program to print multiplication table of n using for loops in reversed order.


table = int(input("Enter a number for which you want the table of : "))

for i in range(10,0,-1):
    print(table*i)
    
