import hashlib

hash_to_crack = "482c811da5d5b4bc6d497ffa98491e38"

passwords = ["123456", "qwerty", "password", "password123", "admin"]

for pwd in passwords:
    if hashlib.md5(pwd.encode()).hexdigest() == hash_to_crack:
        print(f"password found: {pwd}")
        break
    else:
        print("password not found!")