import pandas as pd
# don't pass in the header as pandas does it automatically, we want to skip the 3 footer rows, engine is in C so explicitly pass python
df = pd.read_csv("international-airline-passengers.csv", engine="python", skipfooter=3)

print(df.columns)
# re-assign the column names and pass it as a list
df.columns = ["month", "passengers"]
print(df.columns)
# passing the name into the sq brackets
print(df["passengers"])
# other alternative when we have string names, will not work if the column names have spaces in them
print(df.passengers)
# adding new column, in ML adding a bias column of Ones to the matix with a value of 1's to that column or apply the value function if I don't want to apply the same value to every row
df["Ones"] = 1
print(df.head())

# Using the apply() Function
# Y and M convert to datetime objects and store them in new column in the dataframe
from datetime import datetime
# get the datetime and strip to format the Y
dt = datetime.strptime("1949-05", "%Y-%m")
print(dt)
# put this into a row
df['dt'] = df.apply(lambda row: datetime.strptime(row['month'], "%Y-%m"), axis=1)
# confirm the datetime column has the datetime object
print(df.info())