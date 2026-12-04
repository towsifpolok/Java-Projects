# DreamCar Dealership

A multi-phase Java car dealership application.

## Files

| File | What it is |
| --- | --- |
| `Phase1.java` | First version: income and credit checks, car selection with `switch`, warranty and horsepower options, registration copies, dice and number-guessing games |
| `Phase3.java` | Final version: loads cars and prices from text files into parallel arrays, then adds sales tax, monthly interest, formatted totals and a delivery date |
| `file1.txt` | Car names read by `Phase3.java` |
| `file2.txt` | Car prices read by `Phase3.java` |

## Screenshots

| Welcome message | Income check | Credit score check |
| --- | --- | --- |
| ![Welcome dialog](../Screenshots/welcome%20photo.png) | ![Income input dialog](../Screenshots/income.png) | ![Credit score input dialog](../Screenshots/interest%20rate.png) |

Console interaction: choosing a horsepower package, the updated price, and the number-guessing game.

![Terminal output from DreamCar](../Screenshots/terminal%20interface.png)

## Concepts used

- Input validation with `while` loops
- `if` / `else if`, `switch`, and confirm dialogs for yes/no choices
- Parallel arrays loaded from files with `Scanner`
- String methods (`trim`) and `DecimalFormat` for currency
- `LocalDate` and `ChronoUnit` to calculate delivery time
- `Random` for a number-guessing game

## Run it

From this folder:

```bash
java Phase3.java
```
