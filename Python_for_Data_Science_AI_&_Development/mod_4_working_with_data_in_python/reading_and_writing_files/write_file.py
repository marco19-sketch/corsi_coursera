file1 = open('./new_file.txt', 'w')# writing mode
file1.write('Hello world')
file1 = open("./new_file.txt", "r")# reading mode
print(file1.read())

with open('./new_file.txt', 'w') as file:
    file.write('Hello again !!')

file1 = open("./new_file.txt", "r")  # reading mode
print(file1.read())

file1.close()
# print(file1.read())  ######## error, file is closed

with open("./new_file.txt", "w") as file:
    file.write("This is lineA\n")
    file.write("This is lineB\n")
    file.write("This is lineC\n")

with open('./new_file.txt', 'r') as file:
    print(file.read())

lst = ['One\n', 'Two\n', 'Three\n']
with open('./write.txt', 'w') as f:
    for word in lst:
        f.write(word)

with open('./write.txt', 'r') as f:
    print(f.read())


with open('./readme.txt', 'r') as readfile:
    with open('./write_2', 'w') as writefile:
        for line in readfile:
            writefile.write(line)
    
with open('./write_2', 'r') as read:
    print(read.read())
