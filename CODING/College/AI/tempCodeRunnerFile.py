# str1 = input("Enter anything : ")
# add=[]
# for i in str1:
#     if i.isalnum():
#         add.append(i)
#     else:
#         print("")
# x="".join(add)
# print(x)


str1 = input("Enter anything : ")
lst = []

for i in str1:
    if ord(i)==32 or (ord(i)>=65 and ord(i)<=90) or (ord(i)>=97 and ord(i)<=122 or (ord(i)>=48 and ord(i)<=57)):
        lst.append(i)
    

# ans = "".join(lst)
ans = "".join(lst)
print(ans)
