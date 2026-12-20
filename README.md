# Fibonacci Calculator

Asks how many terms you want and prints that many terms of the Fibonacci sequence, starting from 0 and 1. Written while learning loops in Java.

```text
How many Fibonacci terms do you want to calculate? 8
Fibonacci Sequence (first 8 terms):
0 1 1 2 3 5 8 13
```

## Run

Needs JDK 8 or later. The class is in the `fibonacci` package.

```bash
javac -d out Fibonacci.java
java -cp out fibonacci.Fibonacci
```

## Known issues

- Uses `int`, so terms overflow after the 47th.

---

One of my first Java exercises, kept as a record of where I started. My current projects are on my [GitHub profile](https://github.com/SuleymanKilincc).
