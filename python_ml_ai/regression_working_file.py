import pandas as pd  # datasets
import numpy as np # arrays not lists in py
import sklearn
from sklearn import linear_model
from sklearn.utils import shuffle
# read data, delimiter
data = pd.read_csv("student-mat.csv", sep=";")
# print first 5 lines of dataset with all the attributes
print(data.head())
# print no columns in dataframe
df = pd.DataFrame(data)
print('number columns', len(df.columns))
# trim attributes
data = data[["G1", "G2", "G3", "studytime", "failures", "absences"]]
# make prediction on colunm, label
predict = "G3"
# 2 arrays to setup return dataframe with no G3 in it
x = np.array(data.drop([predict], 1))
y = np.array(data[predict])
# train model, 2 train, 2 tests in 4 different arrays and test the accuracy not to memorize patterns, 
# use 10% (0.1) data into test samples
x_train, x_test, y_train, y_test = sklearn.model_selection.train_test_split(x, y, test_size=0.1)
linear = linear_model.LinearRegression()
linear.fit(x_train, y_train)
# accuracy
acc = linear.score(x_test, y_test)
# detemine student grades at the end of the year
print(acc)

# use model to test it on data, print x and then y values
print('Coefficent: \n', linear.coef_)
print('Intercept: \n', linear.intercept_)

# predict based on a student

# print out all the predictions and show what the input data was for those predictions
predictions = linear.predict(x_test)

for x in range(len(predictions)):
    # print from array of values predictions, input data, the actual value of the grade
    print(predictions[x], x_test[x], y_test[x])
