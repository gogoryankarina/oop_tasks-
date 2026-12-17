# ☕ Java OOP Exercises

### Object-Oriented Programming Practice Repository

A collection of practical Java exercises designed to strengthen understanding of **Object-Oriented Programming (OOP)** through hands-on coding, examples, and automated checks.

---

## 📚 About the Project

This module contains **10 independent topics and 34 TODO tasks** covering the fundamental concepts of Java OOP.

The goal is simple: read the existing code, understand how it works, and complete the missing implementations.

Each topic includes:

- 📖 **Completed Example** — a fully implemented example demonstrating the concept.
- ✍️ **Exercises** — 2–3 practical tasks with missing implementations.
- 💡 **Hints** — step-by-step instructions and guidance for each TODO.
- ▶️ **Demo** — runnable examples with sample inputs and expected outputs.
- 🧪 **Checks** — automated tests for completed implementations.
- ❓ **Review Questions** — conceptual questions in `TODO.md`.

For the complete task list, TODO identifiers, and review questions, see **[TODO.md](TODO.md)**.

---

## 🗂️ Topics & Structure

| # | Topic | Main Concepts | Exercises |
|---|---|---|---|
| 01 | Classes | Instance, Static, Constructors | `Book`, `BookActions` |
| 02 | Strings | `==`, `equals()`, `intern()` | `StringsPredict`, `NullSafeComparison`, `TextProcessing`, `InternPool` |
| 03 | Encapsulation | Data Hiding, Getters, Setters | `BankAccount`, `AccountTools` |
| 04 | Equality | `equals()`, `hashCode()` | `Product`, `ProductCatalog` |
| 05 | Collections | `List`, `Set`, `Map` | `ListFilter`, `DuplicateRemoval`, `WordFrequency` |
| 06 | Interfaces | Interfaces, Implementation | `Rectangle`, `Circle`, `ShapeCalculator` |
| 07 | Inheritance | Extending Classes, `super` | `Truck`, `Motorcycle` |
| 08 | Polymorphism | Method Overriding, Dynamic Dispatch | `Cat`, `Duck`, `Zoo` |
| 09 | Copying | Shallow Copy, Deep Copy | `City`, `Person`, `CopyTools` |
| 10 | Relationships | Aggregation, Composition | `Team`, `Order` |

**Total: 10 topics · 34 TODO tasks**

Recommended learning order: follow the topics from 01 to 10. Each topic is independent, but the sequence moves from fundamental concepts toward more advanced OOP principles.

---

## 🚀 Getting Started

### Requirements

- Java **17 or newer**
- IntelliJ IDEA (recommended) or any Java IDE
- No external libraries required

The project was tested with **JDK 21 and JDK 25**.

### IntelliJ IDEA

1. Open IntelliJ IDEA.
2. Select `File → New → Module from Existing Sources`.
3. Choose the `oop-exercises` directory.
4. Mark the `src` directory as `Sources Root`.
5. Navigate to a demo class, for example:

   `src/exercises/strings/StringsDemo.java`

6. Right-click and select `Run 'StringsDemo.main()'`.

To run the checks, use the corresponding `StringsChecks` class.

### Terminal

Run the commands from the `oop-exercises` directory.

**macOS / Linux**

```bash
javac -encoding UTF-8 -d out $(find src -name '*.java')

java -Dstdout.encoding=UTF-8 -cp out exercises.strings.StringsDemo

java -Dstdout.encoding=UTF-8 -cp out exercises.strings.StringsChecks

java -Dstdout.encoding=UTF-8 -cp out exercises.AllChecks
```

**Windows (Command Prompt)**

```bat
chcp 65001

dir /s /b src\*.java > sources.txt

javac -encoding UTF-8 -d out @sources.txt

java -Dstdout.encoding=UTF-8 -cp out exercises.strings.StringsDemo

java -Dstdout.encoding=UTF-8 -cp out exercises.strings.StringsChecks

java -Dstdout.encoding=UTF-8 -cp out exercises.AllChecks
```

---

## 🧪 Demo & Automated Checks

The project includes two types of runnable classes.

### Demo Classes

Each `...Demo` class demonstrates sample inputs and compares actual results with expected outputs.

| Status | Meaning |
|---|---|
| `[OK]` | Actual result matches the expected result. |
| `[DIFF]` | Actual result differs from the expected result. |
| `[TODO]` | The method has not been implemented yet. |

### Checks Classes

Each `...Checks` class verifies both completed examples and student implementations.

| Status | Meaning |
|---|---|
| `[EXAMPLE ok]` | Completed example works correctly. |
| `[EXAMPLE BUG]` | An error exists in a completed example. |
| `[PASS]` | Student implementation passes the test. |
| `[FAIL]` | Student implementation does not pass the test. |
| `[TODO]` | The task has not been implemented yet. |

Run all checks at once:

```bash
java -Dstdout.encoding=UTF-8 -cp out exercises.AllChecks
```

**Exit codes:**

- `0` — no example bugs or failed student implementations.
- `1` — at least one `[EXAMPLE BUG]` or `[FAIL]` was detected.

Unimplemented TODOs do not count as failures.

---

## 📝 Rules & Guidelines

1. Modify only the methods marked with `TODO` and the `PREDICTION_n` constants in `StringsPredict.java`.
2. Do not modify completed examples, `Demo`, `Checks`, or `support` classes.
3. Read the instructions and hints above each TODO before writing code.
4. Remove the corresponding `UnsupportedOperationException("TODO ...")` after implementing a method.
5. Replace `super("TODO", 0)` in constructors with the correct constructor call, following the relevant instructions.
6. Use only standard Java JDK functionality. No external libraries.
7. Complete the conceptual questions in `TODO.md`.

---

## 👨‍🏫 Notes for Instructors

- Designed as a relatively independent Java module.
- No dependencies on the `bank-system` or `vehicle-rental-management` modules.
- No additional libraries or frameworks.
- No JUnit dependency; checks are implemented using lightweight custom verification utilities.
- No build tool is required.
- The `exercises.support` package contains three helper classes: `Verify`, `CheckRunner`, and `Demo`.
- Topics are independent of one another. `AllChecks` simply executes all topic checks.
- Student solutions are not included in the repository.
- No multithreading, synchronization, or asynchronous programming is covered.

---

**Practice. Understand. Implement. Verify.**

*Learn Java OOP by writing code, not just reading it.*
