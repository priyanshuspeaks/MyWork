# ⭐️NOTE: Tuple are immutable 
# Indexing works same as strings
# It can contain elements of any datatypes

# 🚀 Why Tuples Are Important?
# 	•	Faster than lists
# 	•	Used for fixed data
# 	•	Used in dictionary keys
# 	•	Used for returning multiple values from functions
# Example:
# def get_data():
#     return (10, 20)

# x, y = get_data()


t = (10,20,30,'a','b', "Harry", "Cherry", True)

print(t[6])
# t[6] = "Berry" // ❌Immutable

# empty tupple
t1 = ()
print(type(t1))  # <class 'tuple'>

# single tupple
t2 = (1,)
print(type(t2))  # <class 'tuple'>

# NOTE:
t0 = (1)
print(type(t0))  # <class 'int'>

print(len(t)) # To find lenght of string
print(t[:2]) # Exluding 2
print(t[2:]) # same as t[2:len(basket)]


# NOTE: 
# The "Catch" with Tuples
# While you cannot change the tuple itself, if a tuple contains a mutable item (like a list), 
# you can change the contents of that list!

# A tuple with a list inside
my_tuple = (1, 2, [3, 4])

# This will fail:
# my_tuple[0] = 10 

# This works! (Changing the list inside the tuple)
my_tuple[2][0] = "Changed"

print(my_tuple) # Output: (1, 2, ['Changed', 4])
