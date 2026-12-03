# Can you change the values inside a list which is contained in set S?
# s = {8, 7, 12, "Harry", [1,2]}

# ANswer:
# ❌ You cannot even create that set.
# 🔥 Why?
# Set elements must be:
# 	•	Immutable
# 	•	Hashable

# But list is:
# 	•	Mutable ❌
# 	•	Not hashable ❌
# So Python does not allow list inside a set.

# ✅ What You Can Do Instead
# Use a tuple (immutable version of list):
# But you can't change the value inside tuple as it is immutable
s = {8, 7, 12, "Harry", (1, 2)}
print(s)
