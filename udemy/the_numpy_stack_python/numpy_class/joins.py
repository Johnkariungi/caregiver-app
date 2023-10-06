# data from different tables
# using pandas bring in the two tables
import pandas as pd

t1 = pd.read_csv('table1.csv')
t2 = pd.read_csv('table2.csv')
print(t1)
print(t2)

# join tables on the user_id column using merge
m = pd.merge(t1, t2, on='user_id')
print(m)
# another way like the numpy dot function using pandas
t1.merge(t2, on='user_id')