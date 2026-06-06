class TextAnalyzer(object):

    def __init__(self, text):
        # remove punctuation
        formatted = (
            text.replace(".", "").replace("!", "").replace(",", "").replace("?", "")
        )
        self.fmtd = formatted.lower() 

    def freqAll(self):
        # split text into words
        words = self.fmtd.split()
        # Create dictionary
        d = {}
        for word in set(words): #removing duplicates
            d[word] = words.count(word) #counting words frequency
        return d
    
    def freqOf(self, word):
        if word in self.freqAll():
            return self.freqAll()[word]


text = TextAnalyzer(
    "Hello! How are you? Hello my man, my name is name, what is your name"
)
print(text.fmtd)
print(text.freqAll())
print(f"frequency of the word 'name' is {text.freqOf('name')}")