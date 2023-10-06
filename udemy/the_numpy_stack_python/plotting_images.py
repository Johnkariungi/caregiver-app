import pandas as pd
import matplotlib.pyplot as plt

df = pd.read_csv('../large_files/train.csv')
print(df.shape)
# turn into a matrix, goal is to display an image
M = df.as_matrix()
# grab the 1st image from the dataset
im = M[0,1:] # select 0 of row and all the samples except from index 0, it's not a pixel
print(im.shape) # check the shape, vector of size 784
# reshape function to get a 28 x 28 matrix
im = im.reshape(28, 28)
print(im.shape)
plt.imshow(im) # more like a heatmap than an image
plt.show()
# checklabel to confirm it's a 1
print(M[0,0])
# display image in blk pix value 0 & white, natural
plt.show(im, cmap='gray') # white pixel value 255
# inverse to make it natural
plt.imshow(255 - im, cmap='gray')


