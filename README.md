# EMI Calculator

A simple command-line **EMI (Equated Monthly Installment) Calculator** built in Java. The application calculates the monthly EMI for a loan based on the principal amount, annual interest rate, and loan tenure.

## 📌 Features

- 💰 Accepts loan principal amount
- 📈 Accepts annual interest rate
- 📅 Accepts loan tenure in years
- 🧮 Calculates monthly EMI using the standard EMI formula
- 💻 Simple command-line interface

## 🛠️ Technologies Used

- Java
- Scanner Class
- Math Library (`Math.pow()`)

## 🚀 How It Works

1. Enter the loan principal amount.
2. Enter the annual interest rate (in %).
3. Enter the loan tenure (in years).
4. The program calculates and displays the monthly EMI.

## 📖 EMI Formula

```text
           P × R × (1 + R)^N
EMI = ----------------------------
      (1 + R)^N − 1
```

Where:

- **P** = Principal loan amount
- **R** = Monthly interest rate
- **N** = Loan tenure in months

## 💻 Example Output

```text
Enter the principal loan amount
500000

Enter the annual interest rate (in %)
8.5

Enter the loan tenure in years
10

Your monthly EMI is: 6199.67
```

## 📂 Project Structure

```text
src/
└── day4/
    └── Emicalculator.java
```

## ▶️ How to Run

1. Clone this repository.

```bash
git clone https://github.com/your-username/emi-calculator-java.git
```

2. Open the project in your preferred Java IDE (Eclipse, IntelliJ IDEA, or VS Code).

3. Compile and run `Emicalculator.java`.

## 🎯 Learning Objectives

This project demonstrates:

- Taking user input using the `Scanner` class
- Performing financial calculations
- Using mathematical functions with `Math.pow()`
- Working with variables and arithmetic operations
- Building a simple command-line application

## 🔮 Future Improvements

- Display the total interest payable.
- Display the total amount payable.
- Round the EMI to two decimal places.
- Validate user input.
- Allow multiple EMI calculations without restarting the program.
