# Kotlin Student Records

A Kotlin console application that manages student records using core collection types and functional programming. Built in the Banque Misr x Sprints Rowad 2025 Kotlin track.

##  Features

-  Immutable & mutable collections (`List`, `Map`, `Set`)
-  Skip graduated students using `Set`
-  Transformations using `map` and `filter`
-  Total score using `reduce`
-  Formatted string using `fold`
-  Final report generator function with clean output

##  Sample Output

```text
Student Names: [Mohamed, Laila, Nour, Karim, Malak]
Student Scores: {Mohamed=85, Laila=72, Nour=95, Karim=55, Malak=88}
Graduated Students: [Omar]

Student scores (excluding graduates):
Mohamed scored 85
Laila scored 72
Nour scored 95
Karim scored 55
Malak scored 88

Uppercase Student Names:
MOHAMED
LAILA
NOUR
KARIM
MALAK

Students with scores > 80:
Mohamed: 85
Nour: 95
Malak: 88

Total Score of All Students: 395
Formatted String: Mohamed: 85 | Laila: 72 | Nour: 95 | Karim: 55 | Malak: 88

📋 Passed Students Report:
Mohamed: 85
Laila: 72
Nour: 95
Malak: 88
```

## Run it

Open the folder in IntelliJ IDEA and run `src/Main.kt`, or use the Kotlin compiler from the command line:

```bash
kotlinc src/Main.kt -include-runtime -d student-records.jar
java -jar student-records.jar
```

Screenshots of the console output are in the [screenshots](screenshots) folder.
