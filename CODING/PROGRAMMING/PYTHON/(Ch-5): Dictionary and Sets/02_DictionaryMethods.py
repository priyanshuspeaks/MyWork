# Sample dictionary
student = {
    "name": "Priyanshu",
    "age": 22,
    "marks": 85,
    "lists": [1,2,3]
}

# 1️⃣ Access value
print(student["name"])          # Direct access
print(student.get("age"))       # Safe access (no error if key missing)

# 2️⃣ Add / Update value
student["city"] = "Delhi"       # Add new key
student["marks"] = 90           # Update existing key

# 3️⃣ Remove elements
student.pop("age")              # Remove specific key
student.popitem()               # Remove last inserted item
# del student["name"]           # Another way to delete
# student.clear()               # Remove all items

# 4️⃣ Get keys, values, items - (NOTE: it doesn't return in list, its just a view to showcase by pyhton)
print(student.keys())           # All keys
print(student.values())         # All values
print(student.items())          # Key-value pairs

# 5️⃣ Update using another dictionary
extra = {"course": "BTech", "year": 3, "age": 23}  # Here age will get update while other get added 
student.update(extra)

# 6️⃣ Check membership (checks keys only)
print("name" in student)
print("Priyanshu" in student)   # False (checks keys, not values)

# 7️⃣ Length
print(len(student))

# 8️⃣ Looping
for key in student:
    print(key, student[key])

for key, value in student.items():
    print(key, value)

# 9️⃣ setdefault() → Adds key if not present
student.setdefault("grade", "A")

# 🔟 Copy dictionary
new_student = student.copy()