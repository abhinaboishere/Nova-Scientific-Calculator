# Nova Scientific Calculator

A modern desktop-based Scientific Calculator developed using Java and Java Swing, featuring a dark-themed interface with purple accents.

## Features

- Basic arithmetic operations (Addition, Subtraction, Multiplication, Division)
- Scientific functions (Sin, Cos, Tan, Log, Ln)
- Advanced mathematical operations (Square Root, Powers, Factorial)
- Mathematical constants (Pi and Euler's Number)
- Degree and Radian modes
- Calculation history
- Previous answer functionality
- Error handling
- Modern dark-themed graphical user interface

## Technologies Used

- Java
- Java Swing
- Java AWT
- Object-Oriented Programming

## Project Structure

```text
AdvancedCalculator/
├── src/
│   ├── Main.java
│   ├── calculator/
│   │   └── ExpressionParser.java
│   └── ui/
│       └── CalculatorUI.java
├── .gitignore
└── README.md
```

## How to Run

### Requirements
- JDK 17 or later
- VS Code or any Java IDE

### Compile

```bash
javac -d out src/Main.java src/calculator/ExpressionParser.java src/ui/CalculatorUI.java
```

### Run

```bash
java -cp out Main
```

## Developer

Developed as a Java desktop application project.
