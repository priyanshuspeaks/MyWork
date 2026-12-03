# Dictionary is a collection of key-value pairs
# you can access a specific value using their key (means it is indexed)
# It is unordered, mutable and
# cannot contain duplicate keys

# NOTE:
# In a dictionary, keys are unique.
# If the same key is inserted again (with same or different value),
# the existing key’s value is updated, and no duplicate key is created.
# And its totally acceptable that any two or more key can have same value

# eg:
d = {
    "a": 10,
    "a": 20,
    "b": 20
}
print(d)


d = {}  # empty dict
print(type(d))

student = {
    "name": "Priyanshu",
    "age": 22,
    "marks": 85,
    "lists": [1,2,3]
}

print(student)