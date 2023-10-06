import pandas as pd
# don't pass in the header as pandas does it automatically, we want to skip the 3 footer rows, engine is in C so explicitly pass python
df = pd.read_csv("international-airline-passengers.csv", engine="python", skipfooter=3)

print(df.columns)
