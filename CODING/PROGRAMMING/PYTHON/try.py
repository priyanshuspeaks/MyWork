def welcome(name,ending="Thank you!"):   # These are Arguments (And here is function defination)
    # Here we have default value for ending (if user didn't pass anything in place of ending by default will print)
    print("Welcome,",name)
    print(ending)
    return "done!"

check = welcome("Priyanshu","Thanks for Visiting :)")  # Here passing Parameters (And Function call)
print(check)

