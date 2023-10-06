import requests

image_url = 'https://www.python.org/static/img/python-logo@2x.png'

r = requests.get(image_url)
with open('python_logo,png', 'wb') as f:
    f.write(r.content)