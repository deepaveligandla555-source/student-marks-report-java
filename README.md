# Student Report Card (Java Console App)

A console program that reads students' marks, calculates total, percentage and grade,
prints a formatted report, shows the class topper and supports search by roll number.

## Features
- `Student` class with name, roll number and marks for 5 subjects
- Input read with `Scanner`; marks outside 0-100 are rejected
- Total, percentage and grade calculated in separate methods
- Formatted report table and class topper
- Search by roll number
- Text instead of a number does not crash the program
- Duplicate roll numbers are rejected

## Grading
| Percentage | Grade |
|-----------|-------|
| 90 and above | A |
| 75 - 89.99 | B |
| 60 - 74.99 | C |
| 40 - 59.99 | D |
| below 40 | F |

## How to compile and run
Requires JDK 11 or later.

```
javac Student.java StudentReport.java
java StudentReport
```

## Sample output
```
Enter number of students: 3

--- Student 1 ---
Name: Asha
Roll number: 1
Marks in Sub1 (0-100): 90
... (90 for all 5 subjects)

--- Student 2 ---
Name: Ravi
Roll number: 1
Roll number already exists. Enter a different one.
Roll number: abc
Invalid input. Please enter a number.
Roll number: 2
Marks in Sub1 (0-100): 101
Please enter a value between 0 and 100.
Marks in Sub1 (0-100): 80
...

--------------------------------------------------------------
Roll   Name                 Total   Percentage   Grade
--------------------------------------------------------------
1      Asha                   450       90.00%       A
2      Ravi                   365       73.00%       C
3      Meena                  300       60.00%       C
--------------------------------------------------------------
Class topper: Asha (Roll 1) with 450 marks (90.00%)

Search by roll number (0 to exit): 2
Found: Ravi | Total: 365 | 73.00% | Grade C
```

## Author
Veligandla Deepa
