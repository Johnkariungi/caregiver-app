import pandas as pd
import matplotlib.pyplot as plt
import numpy as np

A = pd.read_csv('data_1d.csv', header=None).as_matrix()
# x axis is 1st while y is 2nd column, colon(:) means select everything in that dimension - that row then build a scatterplot
x = A[:,0]
y = A[:,1]

plt.scatter(x, y)
# plt.show()

x_line = np.linspace(0, 100, 100) # data goes from 0-100 with 100 points to make the line smoother
y_line = 2 * x_line + 1
plt.scatter(x_line, y_line) 
plt.show()