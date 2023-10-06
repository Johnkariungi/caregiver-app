import re

str = "The rain in Spain was Shooting off the Seems"
x = re.search(r"\bS\w+", str) # find the first word that starts with S
print(x.group()) # group prints the whole word


# user input
username = input("Enter username")
print("Username is: " + username)