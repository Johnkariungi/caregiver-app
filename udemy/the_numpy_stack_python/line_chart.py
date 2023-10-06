import matplotlib.pyplot as plt
import numpy as np

x = np.linspace(0, 10, 100) # 100 is the no of points to make the line smoother
# take every value of x and assign a  sin into it
y = np.sin(x)
plt.plot(x, y)
plt.xlabel("Tine")
plt.ylabel("Some function of time")
plt.title("My cool chart")
plt.show()