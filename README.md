# Exam Result Analyzer — Java GUI Application

A desktop application built with **Java Swing**. It manages student marks, displays class statistics, searches records, deletes selected records, and generates a rank list. It uses a graphical interface rather than a console menu.

## Features
- Add student roll number, name and marks (0–100)
- Display student records in a table
- Dashboard cards for total students, highest mark, lowest mark and class average
- Generate a descending rank list
- Search by roll number
- Delete a selected student
- Input validation and duplicate roll-number prevention

## Data Structures and Algorithms
| Concept | Use | Complexity |
|---|---|---|
| ArrayList | Store student records | Append O(1) amortized |
| Linear Search | Find a student by roll number | O(n) |
| Traversal | Calculate highest, lowest and average | O(n) |
| Bubble Sort | Generate rank list | O(n²) average/worst; O(n) best with early exit |

The rank list sorts a copy of the records, preserving the original entry order.

## Project structure
```text
Exam-Result-Analyzer-GUI-Java/
├── src/
│   ├── Main.java
│   ├── Student.java
│   └── ExamResultAnalyzer.java
├── screenshots/
├── README.md
└── .gitignore
```

## Requirements
- JDK 8 or later
- Windows, macOS or Linux desktop

## Compile and run
Run these commands from the project root.

**Windows PowerShell / Command Prompt:**
```powershell
javac -d out src\*.java
java -cp out Main
```

**macOS / Linux:**
```bash
javac -d out src/*.java
java -cp out Main
```
A desktop window titled **Exam Result Analyzer** should open.

## Suggested demo data
| Roll number | Name | Marks |
|---:|---|---:|
| 101 | Rahul | 85 |
| 102 | Priya | 95 |
| 103 | Arun | 75 |

Expected statistics: highest 95 (Priya), lowest 75 (Arun), average 85.00.
Expected rank order: Priya (95), Rahul (85), Arun (75).

## Testing checklist
1. Add the three sample students.
2. Confirm all records appear in the table.
3. Check count = 3, highest = 95, lowest = 75, average = 85.00.
4. Click **Generate Rank List** and verify descending order.
5. Search for roll number 102.
6. Select a row and click **Delete Selected**.
7. Try a duplicate roll number and marks outside 0–100.
8. Try searching with invalid input.

## Limitation
Records are held in memory and are cleared when the application closes. File or database storage can be added as a future enhancement.

## Future enhancements
- Save records to a file or database
- Support multiple subjects and grades
- Export rank lists to CSV/PDF
- Add login and user roles

## Author
Java Data Structures and Algorithms Mini Project
