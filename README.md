# Course Enrollment Tracker

A small Java program that tracks which students are enrolled in each course using a `HashMap<String, ArrayList<String>>` — a map where each key (course code) points to a whole list of values (student names).

## Features

- **Enroll** a student in a course (the course is created automatically the first time)
- **Look up** all students in a course — an unknown course safely returns an empty list instead of `null`
- **Drop** a student from a course — returns `true`/`false` instead of crashing
- **Print a report** of every course and its students, with correct singular/plural labels
- **Manual PASS/FAIL tests** for the core enrollment logic

## Project Structure

```
course-enrollment-tracker/
├── src/
│   ├── CourseEnrollment.java   # Data + logic (HashMap of ArrayLists)
│   └── EnrollmentApp.java      # main() demo + runTests()
├── .gitignore
└── README.md
```

## How to Run

Requires Java (JDK 17+ recommended).

```bash
javac src/*.java
java -cp src EnrollmentApp
```

## Example Output

```
CISC124: [Bao, An]
STAT263: [Bao]
MATH999: []

Drop An from CISC124: true
Drop Linh from CISC124: false
Drop Bao from MATH999: false
CISC124 after drop: [Bao]

=== Enrollment Report ===
CISC124 (2 students):
  - Bao
  - Linh
STAT263 (1 student):
  - Bao

=== Running Tests ===
Test 1 PASS
Test 2 PASS
Test 3 PASS
```

> Note: `HashMap` does not guarantee order, so courses in the report may appear in a different order on your machine.

## Complexity Analysis

Let **C** = number of courses, **k** = number of students in one course, **N** = total enrollments.

| Method | Time | Why |
|---|---|---|
| `enrollStudent` | O(1) average | HashMap lookup + ArrayList append |
| `getStudents` | O(1) average | Single HashMap lookup |
| `dropStudent` | O(k) | `ArrayList.remove` must search the list and shift elements |
| `printReport` | O(C + N) | Visits every course once and every student once |

## What I Learned

- **Map of lists:** `HashMap<String, ArrayList<String>>` groups many values under one key — the Java version of a Python `dict` of `list`s.
- **`null` is dangerous:** `map.get(key)` returns `null` for a missing key, and calling `.add()` on `null` throws a `NullPointerException`. That is why `enrollStudent` checks `containsKey` and creates the list first, and why `getStudents` uses `getOrDefault`.
- **Reference semantics:** `courses.get(course)` returns the *same* list stored inside the map, so adding or removing through it changes the map directly.
- **Two `remove` methods:** `ArrayList` has `remove(Object)` (by value) and `remove(int)` (by index). With `ArrayList<Integer>`, `list.remove(5)` removes the element at index 5, not the number 5.
- **Order of execution matters:** I first added a student *after* calling `printReport()`, so the report never showed them. Java runs `main` top to bottom — the data was correct, but the order was wrong.
- **Static methods:** `runTests()` must be `static` to be called directly from the static `main` method.
