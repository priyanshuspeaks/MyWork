# Print the letter by Replacing with the user name and date entered by user

letter = '''
Dear <|Name|>,
You are selected!
<|Date|>
'''

name = input("Enter your name: ")
date = input("Enter date: ")

print(letter.replace("<|Name|>",name).replace("<|Date|>",date))