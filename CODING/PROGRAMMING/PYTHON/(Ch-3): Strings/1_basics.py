

s1 = 'Priyanshu' # single quote string
s2 = "Priyanshu" # Double quote string (Both s1 and s2 are exactly same)
s3 = '''Twinkle, twinkle, little star,
How I wonder what you are!
Up above the world so high,
Like a diamond in the sky.'''  # Triple quote string (either '''...''' or """ .... """)

# ⭐️ NOTE : String is immutable in python
# Index left to right -> 0,1,2,3,...
# Index right to left -> -1,-2,-3,...

name = "priyanshu Kumar"

char1 = name[1] # Any index character accessing
# name[0] = 'P' ❌ Immutabe
print(char1)

# ⭐️⭐️To access a part of string : ✨str[start,end]
name_part1 = name[4:9] # start from index 4 all the way to 9 (excluding index 9)
# name_part2 = name[-5:-1] # kuma
name_part2 = name[-5:] # This means same as name_part2 = name[-5:len(name)] # ✨Its also a way, works as - If you go out of the index, python automatically stops at the last index
name_part3 = name[:len(name)] # This means same as name_part3 = name[0:len(name)]

print(name_part1)
print(name_part2)
print(name_part3)

# Slicing in string with skip value
slice = name[1:14:3] # index 1 se start kro till index 13 such that every 3rd wala extract kro 
print(slice)


