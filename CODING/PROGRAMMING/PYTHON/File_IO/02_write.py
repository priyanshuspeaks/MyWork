st = "I am writting in the file for the first time!"

f = open("myfile.txt","w")
data = f.write(st)   # whatever you want to write to the file - pass the string in .write()
f.close() 



# Modes of opening of file:

# r - open for reading
# w - open for writing
# a - open for appending   -> End m arite krne k liye
# + - open for updating

f = open("me.txt","a")
data2 = f.write(" I am learning File I/O")

f.close()