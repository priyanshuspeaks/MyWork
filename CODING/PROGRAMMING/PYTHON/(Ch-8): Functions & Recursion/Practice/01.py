# Write a program using functions to find greatest of three numbers.

def greatest(a,b,c):
    if(a>b):
        return a
    elif(b>c):
        return b
    else:
        return c
    
a = int(input("Enter 1st number: "))
b = int(input("Enter 2nd number: "))
c = int(input("Enter 3rd number: "))

print(f"Greatest of three number is {greatest(a,b,c)}")
