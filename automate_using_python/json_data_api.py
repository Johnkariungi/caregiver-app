import requests
import json

# request json data through api
res = requests.get("https://jsonplaceholder.typicode.com/todos")
var = json.loads(res.text)

# view json data
print(var)

# find users with max completed tasks
def find(todo):
    check = todo["completed"]
    max_var = todo["userId"] in users
    return check and max_var

# find the values
value = list(filter(find, todos))

# write value to file
with open("sample.json", "w") as data:
    value = list(filter(keep, todos))
    json.dump(value, data, indent=2)
