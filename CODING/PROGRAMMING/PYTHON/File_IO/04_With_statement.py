# The best way to open and close the file automatically is the with statement.
# You dont need to explicitly close the file.
with open("me.txt") as f:
    print(f.read())
    
    