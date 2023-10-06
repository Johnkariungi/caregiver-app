import pandas as pd

raw_data = {'person': ['Damin', 'Carrie', 'Tom'],
            'location': ['A', 'B', 'C'],
            'compliance': [91, 88, 97]}
df = pd.DataFrame(raw_data, columns=['person', 'location', 'compliance'])
print(df)
# drop column location starting with the 1st 3 letters 
cols = [c for c in df.columns if c.lower()[:3] != 'loc']
df = df[cols]
print(df)