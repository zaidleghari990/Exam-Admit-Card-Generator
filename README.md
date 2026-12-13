<p align="center">
  <img src="assets/banner.png" alt="Exam Admit Card Generator banner" width="100%">
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Paradigm-OOP-blue?style=for-the-badge" alt="OOP">
  <img src="https://img.shields.io/badge/Type-Console%20App-success?style=for-the-badge" alt="Console App">
  <img src="https://img.shields.io/badge/Status-Completed-brightgreen?style=for-the-badge" alt="Status">
</p>

# University Exam Admit Card Generator

A console-based Java application that simulates a university exam portal. The user enters a roll number, the system fetches the student's record (name, attendance, fee status) from a mock database, checks exam eligibility, and prints either an **Admit Card** or a **Rejection Slip**.

This project was developed as an Object-Oriented Programming (OOP) assignment at the **Institute of Mathematics & Computer Science, University of Sindh, Jamshoro**.

> **Note:** All student data in this project is fictional and used for demonstration only.

**Author:** Zaid Leghari
**University:** University of Sindh, Jamshoro
**Institute:** Mathematics & Computer Science
**Roll No:** 134/CSM 2026
**Language:** Java (JDK 8+)
**Project type:** University OOP assignment

---

## Features

- Automatic student lookup by roll number (case-insensitive)
- Eligibility check: minimum **75% attendance** and **fee cleared**
- Separate admit card formats for **Regular** and **Repeater / Improver** candidates
- Clear rejection slip that lists every reason for ineligibility
- Input validation for empty, non-numeric and out-of-range input
- Mock database with 26 sample students

## OOP Concepts Used

| Concept | Where it is used |
|---|---|
| **Abstraction** | `ExamCandidate` is an abstract class with the abstract method `printAdmitCard()` |
| **Encapsulation** | Private fields with getters in `ExamCandidate` and `StudentRecord` |
| **Inheritance** | `RegularCandidate` and `RepeaterCandidate` extend `ExamCandidate` |
| **Polymorphism** | Each child class overrides `printAdmitCard()` with its own hall, seat and timing |
| **Composition** | `StudentDatabase` stores and manages `StudentRecord` objects |

## Project Structure

```
ExamAdmitCard/
├── src/
│   ├── Main.java               # Entry point, user input and flow
│   ├── ExamCandidate.java      # Abstract base class
│   ├── RegularCandidate.java   # Child class: regular students
│   ├── RepeaterCandidate.java  # Child class: repeater / improver students
│   ├── StudentRecord.java      # Data holder for one student
│   └── StudentDatabase.java    # Mock portal database
├── assets/                     # Banner and screenshots
├── .gitignore
└── README.md
```

## How to Run

Make sure the JDK is installed (check with `javac -version`).

```bash
git clone https://github.com/zaidleghari990/ExamAdmitCard.git
cd ExamAdmitCard/src
javac *.java
java Main
```

## Demo Roll Numbers

| Roll No | Scenario |
|---|---|
| `2k26/CSM/101` - `2k26/CSM/122` | Eligible (attendance above 80%, fee paid) |
| `2k26/CSM/123` | Rejected: short attendance (68%) |
| `2k26/CSM/124` | Rejected: fee unpaid |
| `2k26/CSM/125` | Rejected: short attendance and fee unpaid |
| `2k26/CSM/134` | Eligible (project author) |

## Screenshots

**Eligible student: Admit Card**

![Admit Card](assets/admit-card.png)

**Ineligible student: Rejection Slip**

![Rejection Slip](assets/rejection-slip.png)

## Sample Output

```
==========================================
 UNIVERSITY EXAM ADMIT CARD GENERATOR
 By Zaid Leghari | 134/CSM 2026
==========================================
Enter Roll Number (e.g. 2k26/CSM/101): 2k26/CSM/134
Fetching record from university portal...
Record found!
Student Name : Zaid Leghari
Attendance   : 89.5%
Fee Status   : Paid

Select Candidate Category:
1. Regular Student
2. Repeater / Improver
Enter Choice (1-2): 1

==========================================
   UNIVERSITY OFFICIAL EXAM ADMIT CARD
==========================================
Student Name : Zaid Leghari
Roll Number  : 2K26/CSM/134
Candidate    : Regular Student
Attendance   : 89.5% (Satisfactory)
Fee Status   : Cleared
------------------------------------------
Allotted Hall: Auditorium - Hall A
Seat Number  : SEAT-24
Exam Timing  : 09:30 AM to 12:30 PM
==========================================
STATUS: ELIGIBLE TO SIT IN FINAL EXAM [OK]
==========================================
```

## Possible Future Improvements

- Store student data in a file or database instead of hard-coded records
- Add a GUI using JavaFX or Swing
- Export the admit card as a PDF

---

Developed by **Zaid Leghari** | 134/CSM 2026 | University of Sindh, Jamshoro
