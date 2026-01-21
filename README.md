# Scientific Calculator Application (Java)

## Context
This project was developed as part of a **group assignment** in the course **Object-Oriented Programming** .  
The objective was to design and implement a scientific calculator using Java while applying core object-oriented programming principles.

## Objective
The goal of this project is to develop a fully functional scientific calculator that supports basic arithmetic, advanced mathematical functions, and a graphical user interface similar to the iPhone calculator.

## Project Structure
The application is organized into three files:

- **Main.java**  
  Entry point of the application. Responsible for launching the calculator interface.

- **JavaScientificCalculatorFrame.java**  
  Handles the graphical user interface (GUI) using Java Swing.  
  Manages user interactions, button events, and display updates.

- **JavaScientificCalculator.java**  
  Backend computation engine.  
  Implements mathematical operations and evaluation logic.

## Features
The calculator supports:
- Basic arithmetic operations (+, −, ×, ÷, modulo)
- Power and root functions (x², x³, xʸ, √, ʸ√x)
- Logarithmic and exponential functions (ln, log10, eˣ, 10ˣ)
- Trigonometric and hyperbolic functions (sin, cos, tan, sinh, cosh, tanh)
- Factorial computation
- Mathematical constants (π, e)
- Random number generation
- Error handling for invalid operations

## Methodology
- Infix expressions entered by the user are converted to postfix notation.
- Postfix expressions are evaluated using a stack-based algorithm.
- Unary and binary operations are handled with appropriate precedence rules.
- Input validation and exception handling ensure robust computation.

## Tools and Technologies
- Java
- Java Swing (GUI)
- Object-Oriented Programming principles

## How to Run

Clone the repository:
```bash
git clone https://github.com/nafissa-create/OOP-Scientific-calculator.git
cd OOP-Scientific-calculator
javac Main.java JavaScientificCalculator.java JavaScientificCalculatorFrame.java
java Main


