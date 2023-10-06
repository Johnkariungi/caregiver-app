# import modules
# %matplotlib inline
import pandas as pd
import matplotlib.pyplot as plt
import numpy as np

# create dataframe
raw_data = {'first_name' : ['Jared', 'Madison', 'Tammy', 'Jason', 'Amelia'],
            'last_name' : ['Mills', 'Jacobs', 'Allison', 'Michaelson', 'Chaski'],
            'age': [42, 52, 36, 24, 33],
            'number_children': [4, 1, 0, 2, 3],
            'number_pets': [0, 1, 0, 4, 2]}
df = pd.DataFrame(raw_data, columns=['first_name', 'last_name', 'age', 'number_children', 'number_pets'])
print(df)
# find inext of the row with the highest valie in the number_children column
find_max_index_children = df['number_children'].idxmax()
print('Max children found at index:', find_max_index_children)
find_max_index_pets = df['number_pets'].idxmax()
print('Max pets found at index found at', find_max_index_pets)
find_oldest_person_index = df['age'].idxmax()
print('Oldest person found at index', find_oldest_person_index)