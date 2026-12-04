# Java Programming Projects

A collection of Java projects I built, from small labs to larger programs, including **DreamCar**, a multi-phase car dealership application.

**Author:** Towsif Polok · [towsifpolok.github.io](https://towsifpolok.github.io)

## Featured project: DreamCar Dealership

[`dreamcar-dealership-project/`](dreamcar-dealership-project/) is an interactive dealership program built in phases.

- Walks a customer through picking a car, checking income and credit score, and getting an interest rate
- Calculates Virginia sales tax, monthly interest, and a formatted total price
- Loads car names and prices from text files into parallel arrays
- Uses input-validation loops, confirm dialogs, date math for delivery time, and a number-guessing bonus game

### Screenshots

| Welcome message | Income check | Credit score check |
| --- | --- | --- |
| ![Welcome dialog](Screenshots/welcome%20photo.png) | ![Income input dialog](Screenshots/income.png) | ![Credit score input dialog](Screenshots/interest%20rate.png) |

Console interaction: choosing a horsepower package, the updated price, and the number-guessing game.

![Terminal output from DreamCar](Screenshots/terminal%20interface.png)

## Weekly labs and practice

| Folder | Topics |
| --- | --- |
| [week02-variables-and-input](week02-variables-and-input/) | Variables, `Scanner` input, string methods |
| [week03-if-else-and-switch](week03-if-else-and-switch/) | if / else if / else, `switch`, random numbers, Magic 8 Ball |
| [week04-nested-if-and-switch](week04-nested-if-and-switch/) | Nested if statements, switch with input dialogs |
| [week05-logical-operators-and-loops](week05-logical-operators-and-loops/) | `&&` / `\|\|` / `!`, while, do-while, and for loops |
| [week06-loops-and-images](week06-loops-and-images/) | Post-test loops, trivia game, displaying an image with Swing |
| [week07-nested-loops-and-dialogs](week07-nested-loops-and-dialogs/) | Nested loops, `JOptionPane` input, Hangman |
| [week08-methods](week08-methods/) | Writing and calling methods |
| [week09-methods-practice](week09-methods-practice/) | Methods with parameters and return values (billing, travel, games) |
| [week10-arrays](week10-arrays/) | Arrays, sorting, linear and binary search, random values |
| [week11-parallel-arrays](week11-parallel-arrays/) | Parallel arrays |
| [week12-file-input-output](week12-file-input-output/) | Reading and writing `.txt` files, loading files into arrays |
| [week13-strings-and-exceptions](week13-strings-and-exceptions/) | String methods, password validation, `try`/`catch` |
| [week14-dates-and-review](week14-dates-and-review/) | `LocalDate` / `LocalTime`, date math, final exam review |

## How to run

You need a JDK (Java 17 or newer). Open a terminal **in the program's folder** so it can find its `.txt` data files, then run:

```bash
java Phase3.java
```

Java 11+ compiles and runs a single-file program in one step. In VS Code, right-click a week's folder, choose **Open in Integrated Terminal**, and run `java FileName.java` there.

Most programs use `JOptionPane` dialog boxes, so they need a desktop environment.
