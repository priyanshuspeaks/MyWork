# Write a python program using function to convert Celsius to Fahrenheit.

def tempchange(c):
    return c*(9/5) + 32

cel = int(input("Enter temp. in celcius: "))

print(f"Temp. in Feren. is {tempchange(cel)}")
