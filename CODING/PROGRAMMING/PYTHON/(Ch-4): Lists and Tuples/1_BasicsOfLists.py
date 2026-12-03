# ⭐️NOTE: List are fully flexible and ✨mutable. 
# Indexing works same as strings
# It can contain elements of any datatypes

basket = ["Apple", "Orange", 5, 3.14, True, False, "Rohit", None]

print(basket[1])
print(basket[3])
print(basket[4])
print(basket[7])

basket[0] = "Grapes"
basket[4] = 99.9999
print(basket)

print(len(basket)) # To find lenght of string
print(basket[:2]) # Exluding 2
print(basket[2:]) # same as basket[2:len(basket)]

