# WAP to find out whether a post is taking about Priyanshu or not

post = input("Enter post: ")

if("Priyanshu".lower() in post.lower()):
    print("This post is taking about Priyanshu")
else:
    print("This post is not taking about Priyanshu")