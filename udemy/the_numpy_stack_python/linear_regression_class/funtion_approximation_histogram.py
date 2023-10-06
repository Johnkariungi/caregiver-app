import pandas as pd
import matplotlib.pyplot as plt
import numpy as np

A = pd.read_csv('data_1d.csv', header=None).as_matrix()
# x axis is 1st while y is 2nd column, colon(:) means select everything in that dimension - that row then build a scatterplot
x = A[:,0] #select all the samples but just 1 of the columns
y = A[:,1]

plt.hist(x)
#plt.show()
R = np.random.random(10000) # 10k datapoints
plt.hist(R, bins=20) # bins is to split the blocks and still remain uniform
#plt.show()
y_actual = 2 * x + 1 # randomly distributed error points
residuals = y - y_actual # subtract to get a normal distribution of data checked using a scatterplot
plt.hist(residuals) # 100 data points & not very accurate
plt.show()