import numpy as np
import matplotlib.pyplot as plt
from scipy.stats import multivariate_normal as mvn # import module
''' sample from a multivariate distribution 
where the normal dimensions aren't necessary 
independent from one another - a full covariance matix '''
# define the covariance of 1 in the 1st and 3 in the 2nd dimension, covariant between the two dimensions is 0.8
cov = np.array(([1, 0.8], [0.8, 3])) 
# put the mean at 0,2
mu = np.array([0,2])
# create some random values
r = mvn.rvs(mean=mu, cov=cov, size=1000)
# scatterplot to see the corelation
#plt.scatter(r[:,0], r[:,1])
#plt.axis('equal')
#print(plt.axis('equal'))
#plt.show()

# can also run this samples using numpy as well with same parameters
r = np.random.multivariate_normal(mean=mu, cov=cov, size=1000) 
plt.scatter(r[:,0], r[:,1])
plt.axis('equal')
print(plt.axis('equal'))
plt.show()

