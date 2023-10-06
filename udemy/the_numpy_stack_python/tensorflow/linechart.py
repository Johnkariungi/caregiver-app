import matplotlib.pyplot as plt
import numpy as np

x = np.linspace(0, 10, 100) # 100 is # of points
y = np.sin(x)
plt.plot(x, y)
# add labels
plt.xlabel("Time")
plt.ylabel("Some function of time")
plt.title("My cool chart")
plt.show()