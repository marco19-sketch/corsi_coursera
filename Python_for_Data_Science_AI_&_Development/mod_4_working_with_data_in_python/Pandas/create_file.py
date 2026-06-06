import pandas as pd

# Complete music dataset
data = {
    "Track": [
        "Bohemian Rhapsody",
        "Billie Jean",
        "Imagine",
        "Like a Rolling Stone",
        "Hey Jude",
        "Smells Like Teen Spirit",
        "Hotel California",
        "Thriller",
        "Stairway to Heaven",
        "Yesterday",
    ],
    "Artist": [
        "Queen",
        "Michael Jackson",
        "John Lennon",
        "Bob Dylan",
        "The Beatles",
        "Nirvana",
        "Eagles",
        "Michael Jackson",
        "Led Zeppelin",
        "The Beatles",
    ],
    "Genre": [
        "Rock",
        "Pop",
        "Pop",
        "Rock",
        "Rock",
        "Grunge",
        "Rock",
        "Pop",
        "Rock",
        "Pop",
    ],
    "Year": [1975, 1982, 1971, 1965, 1968, 1991, 1977, 1982, 1971, 1965],
    "Duration_Seconds": [355, 294, 183, 370, 431, 301, 391, 357, 482, 125],
    "Popularity_Score": [95, 98, 97, 94, 96, 99, 93, 98, 97, 95],
    "Album": [
        "A Night at the Opera",
        "Thriller",
        "Imagine",
        "Highway 61 Revisited",
        "Hey Jude",
        "Nevermind",
        "Hotel California",
        "Thriller",
        "Led Zeppelin IV",
        "Help!",
    ],
}

df = pd.DataFrame(data)
df.to_csv("music.csv", index=False)
print(" music.csv has been created in your current directory!")
print(f"\n File contains {len(df)} songs")
print("\n📋 Preview:")
print(df.to_string())
