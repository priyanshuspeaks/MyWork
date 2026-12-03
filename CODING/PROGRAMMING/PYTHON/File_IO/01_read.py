# whatever data program generate during the execution of program is being store in the disk (as permanent data) and want to take use of already stored data in program execution by writting or reading in file is known File i/o

f = open("me.txt")  # in general it takes open("file name", "r or w") -> read or write, by default it is "r" 
data = f.read() 
print(data)
f.close()





