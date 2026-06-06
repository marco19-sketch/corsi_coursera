import numpy as np
import pandas as pd
import requests
from io import StringIO

# Extract table by web scraping using 'requests', 'StringIO' & 'pandas'
URL = "https://en.wikipedia.org/wiki/List_of_countries_by_GDP_(nominal)"

headers = {  # wikipedia blocks requests from script environments, the header fakes a browser request!
    "User-Agent": "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36"
}
res = requests.get(URL, headers=headers)
tables = pd.read_html(StringIO(res.text))
# print(tab_3)

df = tables[2]
# print(df)

# rename columns with numbers
df.columns = range(df.shape[1]) # type: ignore

# print(df)
# slicing the dataframe
df = df[[0, 2]]

# print(df)

df = df.iloc[1:11, :2]
# print(df)

#renaming columns
df.columns = ['Country', 'GDP (Million USD)']
# print(df)

print(type(['GDP (Million USD)']))

df["GDP (Million USD)"] = df["GDP (Million USD)"].astype(int) 

# print(type(df.iloc[1, 1]))

df["GDP (Million USD)"] = df["GDP (Million USD)"]/1000

# print(df)

df["GDP (Million USD)"] = np.round(df["GDP (Million USD)"], 2)

# print(df)

dfB = df.rename(columns = {'GDP (Million USD)': 'GDP (Billion) USD'})

print(dfB)

# save DataFrame to a csv file 
dfB.to_csv('./Largest_economies.csv')