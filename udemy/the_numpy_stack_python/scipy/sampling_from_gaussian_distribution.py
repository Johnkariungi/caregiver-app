import numpy as np
import matplotlib.pyplot as plt

r = np.random.randn(10000) # sampling from a normal std distribution
# plt.hist(r, bins=100) # more bins coz we have nore data points - 10,000
# plt.show() # verify that it's indeed normal
# sample from gaussian distribution, use same function but scale it - abitraliy
# r = 10*np.random.randn(10000) + 5 # std diviation 10, mean 5 - the reverse of converting a non-standard sample into a standard normal sample
# plt.hist(r, bins=100)
# plt.show()
''' in ML we work with data that is muti-dinensional 
    supose i want to sample from a 2d gussian with mean 0 & variance 1 
    It's called a spherical gussian coz each dimnesion is un-corelated independent of the other & of the same variance
    when we plot the data it should come out as a circle using the same function but add more dimensions '''
r = np.random.randn(10000, 2)
# verify using as scatterplot
# plt.scatter(r[:,0], r[:,1])
# plt.show()
# std deviation 5, mean 2
r[:,1] = 5*r[:,1] + 2
plt.scatter(r[:,0], r[:,1])
plt.show()

