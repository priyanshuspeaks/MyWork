# Write a program which finds out whether a given name is present in a list or not.

lst = {"Priyanshu", "Rohit", "Kaif", "Subham", "Vikky"}

name = input("Enter your name: ")

if(name in lst):
    print("Your name is in the list")
else:
    print("Your name is not in the list")
