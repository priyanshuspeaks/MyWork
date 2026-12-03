# Largest of 4 number

n1 = int(input("Enter 1st number: "))
n2 = int(input("Enter 2nd number: "))
n3 = int(input("Enter 3rd number: "))
n4 = int(input("Enter 4th number: "))

if(n1>n2 and  n1>n3 and n1>n4):
    print(f"{n1} is the largest")
elif(n2>n3 and n2>n4):
    print(f"{n2} is largest")
elif (n3>n4):
    print(f"{n3} is largest")
else:
    print(f"{n4} is largest")