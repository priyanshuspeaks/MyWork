
# Revision: (upper, lower, title, capitalize), (find, count, replace), (strip, split, join), (startswith, endswith, in, not in)

# Sample string
text = "  priyanshu kumar  "

# 1️⃣ len() → Length (includes spaces)
print("Length:", len(text))

# 2️⃣ Case Conversion → upper(), lower(), title(), capitalize()
print("Upper:", text.upper())
print("Lower:", text.lower())
print("Title:", text.title())            # every word 1st letter will be in capital
print("Capitalize:", text.capitalize())  # 1st Char will get in upper case and all other in lower case.
# A space cannot be capitalized.So nothing changes visually.

# 3️⃣ find() → Returns index of first occurrence (-1 if not found)
print("Find 'ans':", text.find("ans"))

# 4️⃣ count() → Counts occurrences
print("Count 'a':", text.count("a"))

# 5️⃣ replace(old, new) → Replaces substring
print("Replace:", text.replace("kumar", "sah"))

# 6️⃣ strip() → Removes spaces from both sides
clean = text.strip()
print("Strip:", clean)

# 7️⃣ split() → Converts string to list
words = clean.split(" ")
print("Split:", words)

# 8️⃣ join() → Converts list back to string
print("Join:", "-".join(words))

# 9️⃣ Slicing → Extract part of string
print("First 5 chars:", clean[:5])
print("Last 5 chars:", clean[-5:])
print("Reverse:", clean[::-1])

# 🔟 Checking & Membership → startswith(), endswith(), in
print("Starts with 'priy':", clean.startswith("priy"))
print("Ends with 'kumar':", clean.endswith("kumar"))

# in, not in
print("'ans' in string:", "ans" in clean)
print("'Hey' in string:", "Hey" not in clean)