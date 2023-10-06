import pandas as pd
import matplotlib.pyplot as plt

df = pd.read_csv('../large_files/train.csv')
# check the shape of the dataframe knowing the size, 420000 samples and 785 columns
print(df.shape)
# turn into matrix
M = df.as_matrix()
# the goal is to display an image. grap the 1st image on the dataset
im = M[0.1:] # ignore the 1st colunm 0
print(im.shape) # saved as vector of size 784 for compression
im = im.reshape(28,28) # want a 28x28 matrix which represents and image using np reshape function
print(im.shape) # check shape again just to be sure
plt.imshow(im) # plt image
#plt.show() # displays image as heat map
print(M[0,0]) # check the label, it's indeed a 1
plt.imshow(im, cmap='gray') # show map as natural - BW
#plt.show() # white 0, blk pixel value 255
plt.imshow(255 - im, cmap='gray') # plt the inverse, white background with black pen markings
plt.show()