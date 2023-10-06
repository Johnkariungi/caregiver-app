X = [] # create list
import numpy as np

# loop through each line
for line in open("data_2d.csv"):
    row = line.split(',') # row is a list that contains a list with each row value, split lines by commas
    sample = map(float, row) # pass the strings into floats to result in numerical values with a map functions
    X.append(sample) # append sample to list

print(np.matrix(X)) # result is a list of lists

X = np.array(X) # convert to numpy array
result = set(X)
print(result)
print(list(X))
print(X.shape) # check the shape