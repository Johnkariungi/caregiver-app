import json
import requests

ini_str = {'James': 12, 'Jane': 34, 'Mark': 32, 'Mary': 27 }
# print initial str
ini_str = json.dumps(ini_str)
print("initial str", ini_str)
print("type of object", type(ini_str))

# convert str to json
final_dictionary = json.loads(ini_str)

# print final result
for sub in final_dictionary:
    print(str(sub), ':', str(final_dictionary[sub]))


