import pandas as pd

X = pd.read_csv("data_2d.csv", header=None)
print(type(X))
X.info()
# preview of the first few rows in the dataframe
print(X.head())
# pass number for specific num of rows starting at 0
print(X.head(10))
# print(X[0,0]) # print the first level of the array
M = X.values  # matix() datatype
print(type(M))# result is numpy array
print(X[0]) # get the entire colunm of X with index of 0
print(type(X[0])) # object type of series
print(X.iloc[0]) # how to get a row or print(X.ix[0]) # depricated
print(type(X.iloc[0]))
print(X[[0,2]]) # select more than 1 column at at time

# select based on criteria where the 0 columns has values less than 5 
# (to verify the values for every row is less than 5) sq bracket, selected value less than 5
print(X[ X[0] < 5 ]) 
print(X[0] < 5) # values are a 1d object but boolean
print(type(X[0] < 5))