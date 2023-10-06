import pandas as pd

data = {'name' : ['Jack', 'Mason', 'Tanya', 'Jim', 'Amelia'],
        'tenure': [42, 52, 36, 24, 73],
        'employees': [4, 24, 31, 2, 3],
        'inventory':[25, 94, 57, 62, 70]}
df = pd.DataFrame(data, columns = ['name', 'tenure', 'employees', 'inventory'])

print(df)
print(df.corr()) # corr function in pandas
print(df.corr(method='pearson'))
print(df.corr(method='kendall'))
print(df.corr(method='spearman'))