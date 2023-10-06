import os.path
from os import path

def main():
    # print the name of OS
    print("Name of OS: " + os.name)
    # check for item existence and type
    print("Item exists: " + str(path.exists("text.txt")))
    print("Item is a file: " + str(path.isfile("text.txt")))
    print("Item is a directory: " + str(path.isdir("text.txt")))
if __name__ == "__main__":
    main()