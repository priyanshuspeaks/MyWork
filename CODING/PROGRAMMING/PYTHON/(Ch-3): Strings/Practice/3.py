# WAP to detect double space in the string

s = input("Enter a string: ")

if(s.find(" ")==-1):
    print("Double space not detected.")
else:
    print("Double space detected.")
