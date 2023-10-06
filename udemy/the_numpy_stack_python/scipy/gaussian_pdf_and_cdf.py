''' using Scipy is faster to calculate(square, divide, exponetial, square root) 
for Gaussian (most common distribution) PDF - Pobability Density Function '''
# import norm module
from scipy.stats import norm
import numpy as np
# find prob of 0 from std normal distribution lib
print(norm.pdf(0))
# loc = mean, scale = std diviation of 10 which corresponds to a variance of 100
print(norm.pdf(0, loc=5, scale=10)) # result as expeceted has a much smaller probability
''' often need to calculate the propulation densities within an array, 
    my 1st instinct is to use a for loop for each pdf element wise calculations,
    similar to the numpy functions '''
# create rand array
r = np.random.randn(10)
# calcualte the prob values contained in an array, don't use the first instinct of using a for loop to calculate the values in a pdf
# function element wise calculations
print(norm.pdf(r))
''' commmon calculation is the log of pdf, +(log) data samples is faster than *(joint). Adding saves time and cheaper operation than multipication
    the log of Gussian PDF (much faster since no exponential- saves time cox exponential is also a costly operation!), a lot of the time it's better
    to work with the log of the probabilty other than the pdf, conviently there's a function for that too '''
print(norm.logpdf(r))

# Using cdf - cumumlative distribution function -  integral of the pdf from minus infinity to x
# compute it numerically with a function is Scipy
print(norm.cdf(r))
print(norm.logcdf(r)) # using log

