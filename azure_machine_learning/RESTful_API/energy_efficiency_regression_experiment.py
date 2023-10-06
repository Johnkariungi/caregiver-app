import urllib
import json

'''
Simple predictive analysis model using Azure Machine Learning Studio.
Imported dataset ("ingest data") to create an experiment. Defined the logic in the visual designer and trained the model. 
Finally, tested and published the experiment as a web service common to any AI solution to build.
'''

data = {
    "Inputs" : {
        "input1":
        {
            "ColumnNames" : ["WallArea",  "RoofArea", "OverllHeight", "GlazingArea", "HeatingLoad"],
            "Values" : [ ["0", "0", "0", "0", "0"], ["0", "0", "0", "0", "0"], ]
        },
        "GlobalParameters" : {

        }
    }
}

body = str.encode(json.dumps(data))

url = 'https://ussouthcentral.services.azureml.net/workspaces/035210703e194a209add58c01590d613/services/3ae183b48ed74d068f3c4f2c652ff609/execute?api-version=2.0&details=true'
api_key = ''
headers = {'Content-Type' : 'application/json', 'Authorization' :('Bearer ' + api_key)}

req = urllib.request.Request(url, body, headers)

try:
    response = urllib.request.urlopen(req)
    result = response.read()
except urllib.error.HTTPError, error:
    print("The request failed with status code: " + str(error.code))
    # print the headers - they include the request ID and the timestamp, useful for debugging the failure.
    print(error.info())
    print(json.loads(error.read()))
