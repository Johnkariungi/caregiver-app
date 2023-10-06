import shutil
import os


path = "/Users/admin/Projects/automate_using_python/copy"
source = "/Users/admin/Projects/automate_using_python/text.txt"
#print("Source: ", os.listdir(source))
destination = "/Users/admin/Projects/automate_using_python/copy/text(copy).txt"
#print("Destination: ", os.listdir(destination))

try:
    shutil.copyfile(source, destination)
    print("File copied successfully ", os.listdir(path))
except shutil.SameFileError:
    print("Source and destination represents the same file.")
except IsADirectoryError:
    print("Destination is a directory.")
except PermissionError:
    print("Permission denied.")
except:
    print("Error occurred while copying file.")