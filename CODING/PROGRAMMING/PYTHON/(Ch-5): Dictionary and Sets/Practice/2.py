# WAP to input eight numbers from the user and display all unique numbers entered at once

s = set()

i1 = input("Enter 1st number: ")
s.add(int(i1))

i2 = input("Enter 2nd number: ")
s.add(int(i2))

i3 = input("Enter 3rd number: ")
s.add(int(i3))

i4 = input("Enter 4th number: ")
s.add(int(i4))

i5 = input("Enter 5th number: ")
s.add(int(i5))

i6 = input("Enter 6th number: ")
s.add(int(i6))

i7 = input("Enter 7th number: ")
s.add(int(i7))

i8 = input("Enter 8th number: ")
s.add(int(i8))
 
print(s)