import pandas as pd
import matplotlib.pylab as plt

raw_data = {'first_name': ['Tom','Mary', 'Jurnell'],
            'age': [24, 35, 46]}
df = pd.DataFrame(raw_data, columns=['first_name', 'age'])
print(df)
# assign name col fav colors
df['color'] = ['blue', 'black', 'orange']
print(df)

# new tips, tricks and hacks for data scientists