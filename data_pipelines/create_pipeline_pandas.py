import pandas as pd

# create empty dataframe
df = pd.DataFrame()

# create column
df['name'] = ['Damain', 'Sarah', 'Ray']
df['employed'] = ['Yes', 'Yes', 'No']
df['age'] = [32, 29, 19]

# view dataframe
print(df)

# create a function
def mean_age_by_group(dataframe, col):
    # group the data by a colunm and return the mean age per group
    return dataframe.groupby(col).mean()

# create a function
def uppercase_colunm_name(dataframe):
    # cap all the column headers
    dataframe.columns = dataframe.columns.str.upper()
    # return dataframe
    return dataframe

# create pipeline that applies both functions(chain functions in pandas)
def pipelines (newpipe):
    newpipe = (df.pipe(mean_age_by_group, col='employed')
        # then apply the uppercase function
        .pipe(uppercase_colunm_name)
        )
    return newpipe
print(pipelines)

