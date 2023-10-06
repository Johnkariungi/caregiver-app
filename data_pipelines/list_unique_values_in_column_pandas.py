import pandas as pd

# helpful in Excel using pandas

raw_data = {'name': ['Liam', 'Sasha', 'Liam'],
            'year': [2003, 2003, 2005],
            'car_type': [3, 1, 5]}
df = pd.DataFrame(raw_data, index=['Chicago', 'Santa Cruz', 'Nashville'])
print(df)
print_unique = df.name.unique()
print(print_unique)
