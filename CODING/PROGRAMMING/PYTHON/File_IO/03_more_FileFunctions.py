# 1. .readlines() read all the lines of the file and return a list of line as string.

f = open("multiLineFile.txt")

# lines = f.readlines()

# print(lines)
# print(type(lines))

# f.close()

# # 2. readline() read one line at a time

# f = open("multiLineFile.txt")

# line1 = f.readline()
# print(line1, type(line1))

# line2 = f.readline()
# print(line2, type(line2))

# line3 = f.readline()
# print(line3, type(line3))

# line4 = f.readline()
# print(line4, type(line4))

# line5 = f.readline()
# print(line5, type(line5))

# print("To verify 5th line printed is a empty string or not : ", line5=="")

# # we can print the same this using the loop
# Printing line by line 
line = f.readline()
while line!="":
    print(line, end="")
    line = f.readline()

f.close()
