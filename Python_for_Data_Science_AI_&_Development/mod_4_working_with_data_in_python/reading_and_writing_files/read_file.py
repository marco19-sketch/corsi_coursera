file = open('./readme.txt', 'r')
print(file.name)
print(file.read(),'\n')

with open('./readme.txt', 'r') as f1:
    f = f1.readline()
    print(f)
    f = f1.readline()
    print(f)
    print('mode',f1.mode)
    f=f1.read()
    print(f)
    f=f1.read()
    f=f1.seek(4)
    print(f)
print(' closed?', f1.closed)

with open("./readme.txt", "r") as f1:
    f = f1.read()
    print(f)
print(f)

with open('./read_2.txt', 'r') as f2:
    fx = f2.readline(4)
    print(fx)
    fx = f2.readline(10)
    print(fx)
    f2.seek(24)
    chars = f2.read(5)
    print('chars:' , chars)
    fx = f2.readline()
    print(fx)
    


