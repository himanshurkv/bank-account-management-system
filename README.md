# Bank Account Management System

A simple console application in Java for managing bank accounts. It shows the main principles of Object-Oriented Programming: encapsulation, inheritance, polymorphism and abstraction.

**Video demonstration:** _add your video link here_

## Features

- Open a Savings or Current account
- Deposit money
- Withdraw money
- Check balance

## Rules

- **Savings account:** must keep a minimum balance of 100 (also needed to open the account)
- **Current account:** can go into overdraft down to -500
- Deposits and withdrawals must be greater than 0
- Every account gets a unique account number, starting at 1001

## How to run

Requirements: Java JDK 8 or newer.

**IntelliJ IDEA:** open the `BankSystem` folder, mark `src` as Sources Root, open `Main.java` and click Run.

**Command line:**
```bash
cd src
javac *.java
java Main
```

## Class structure

```
BankAccount (abstract)
 ├── SavingsAccount   minimum balance 100
 └── CurrentAccount   overdraft up to 500

Bank ── has-a ──> ArrayList<BankAccount>
Main                console menu
```

## OOP concepts used

| Concept | Where |
|---|---|
| Encapsulation | Private fields in `BankAccount`; balance only changes through `deposit()` / `withdraw()` |
| Inheritance | `SavingsAccount` and `CurrentAccount` extend `BankAccount`, using `super(...)` |
| Abstraction | Abstract class `BankAccount` with abstract methods `withdraw()` and `getAccountType()` |
| Runtime polymorphism | `account.withdraw(amount)` in `Main` runs the Savings or Current rule depending on the real object |
| HAS-A relationship | `Bank` has a list of `BankAccount` objects |
| Static / final | `static nextAccountNumber` counter; constants `MINIMUM_BALANCE`, `OVERDRAFT_LIMIT` |
| Collections | `ArrayList<BankAccount>` |
| Exception handling | `NumberFormatException` caught when the user types invalid numbers |
