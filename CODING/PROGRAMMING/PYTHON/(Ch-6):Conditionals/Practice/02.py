# Write a program to find out whether a student has passed or failed if it requires a
# total of 40% and at least 33% in each subject to pass. Assume 3 subjects and take marks as an input from the user.

print("Enter marks of 3 subjects: ")
m1 = int(input("Enter 1st subject marks: "))
m2 = int(input("Enter 2nd subject marks: "))
m3 = int(input("Enter 3rd subject marks: "))

avg = (m1+m2+m3)/3

if(m1>=33 and m2>=33 and m3>=33 and avg>=40):
    print("Passed")
else:
    print("Failed")