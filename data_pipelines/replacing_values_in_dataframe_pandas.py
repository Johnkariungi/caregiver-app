import pandas as pd
import numpy as np
''' real world raw data isn't prestine and need to manipulate the data
    Don't have to replace values in Excel but do it all in pandas, ML
'''
raw_data = {'first_name' : ['Jarvis', 'Megan', 'Regan'],
            'last_name' : ['Smith', 'Jones', 'Brown'],
            'visit_1_spend' : [14.50, -999, 445.25],
            'visit_2_spend' : [37.55, 98.45, -999]} # -999 is a place holder
df = pd.DataFrame(raw_data, columns=['first_name', 'last_name', 'visit_1_spend', 'visit_2_spend'])
print(df)
# get rid of the -999, not actully a number for analysis using sckit learn
replace_nums = df.replace(-999, np.nan)
print(replace_nums)
# another problem in datasets especially for WEKA, then replace the ?
raw_data_1 = {'first_name': ['Jay', 'Maria', 'Jane'],
                'last_name': ['Zee', 'Carey', 'Doe'],
                'visit_3_spend': [14.50, '?', 445.25],
                'visit_4_spend': [37.55, 98.54, '?']}
df1 = pd.DataFrame(raw_data_1, columns=['first_name', 'last_name', 'visit_3_spend', 'visit_4_spend'])
print(df1)
replace_nums1 = df1.replace('?', np.nan)
print(replace_nums1)