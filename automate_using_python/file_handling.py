import os

# add line to file, use "w" to overwrite 
f = open("text.txt", "a")
f.write("Adding content to the file.\n")
f.close()

f = open("text.txt", "r")
print(f.read())
#for x in f:
   # print(x)
f.close()

# remove file
path_file = "demofile.txt"
if os.path.exists(path_file):
    os.remove(path_file)
else:
    print("the file " + path_file + " does not exist.")