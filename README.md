# DCIT 201 – Programming I
## Assignment 1: Object-Oriented Programming Principles in Java

### Student Information

- **Full Name:** Raheem Nortei Adom
- **Student ID:** 22445246
- **Course:** DCIT 201 – Programming I
- **Academic Year:** 2026/2027
- **GitHub Repository:** https://github.com/Raheemadom-87/dcit201-assignment1-java-22445246

### Project Description

This assignment demonstrates the four fundamental principles of object-oriented programming in Java: encapsulation, inheritance, polymorphism and abstraction.

### Project Structure

- `q1-encapsulation` – Mobile Money Wallet
- `q2-inheritance` – Transport Fare System
- `q3-polymorphism` – Staff Payroll System
- `q4-abstraction` – Student Notification Service

### How to Compile and Run

Open a terminal in the relevant question folder and execute the commands below.

**Question 1 – Encapsulation**
```bash
javac *.java
java WalletTest
```

**Question 2 – Inheritance**
```bash
javac *.java
java VehicleTest
```

**Question 3 – Polymorphism**
```bash
javac *.java
java PayrollTest
```

**Question 4 – Abstraction**
```bash
javac *.java
java NotificationTest
```

### Program Outputs

#### Question 1 – Encapsulation
INITIAL WALLET DETAILS
Rashid (024****570): GHS 0.00
Umar (053****119): GHS 0.00

DEPOSIT TESTS
Rashid deposits GHS 1000: true
Rashid deposits GHS 0: false
Rashid's balance: GHS 3000.0

WITHDRAWAL TESTS
Withdrawal with wrong PIN: false
Withdrawal with correct PIN: true
Rashid's balance: GHS 2650.0

TRANSFER TEST
Rashid transfers GHS 190 to Umar: true
Rashid's balance: GHS 2460.0
Umar's balance: GHS 190.0

INSUFFICIENT BALANCE TEST
Rashid withdraws GHS 4000: false
Rashid's balance: GHS 2460.0

DAILY LIMIT TEST
Rashid deposits GHS 5000: true
Rashid withdraws GHS 4500: false
Rashid's balance: GHS 7460.0

PIN CHANGE TEST
Change PIN with correct old PIN: true
Withdrawal with old PIN: false
Withdrawal with new PIN: true

INVALID PHONE NUMBER TEST
Invalid wallet creation rejected: Phone number must be 10 digits starting with 0.

FINAL WALLET DETAILS
Rashid (024****570): GHS 7410.00
Umar (053****119): GHS 190.00
Rashid transaction count: 5
Umar transaction count: 1

#### Question 2 – Inheritance
VEHICLE FARE TEST
Vehicle information: 
Reg: GR-1234-24 | Capacity: 15 | Route: Legon to Madina
Fare for 20km: GHS21.0
Vehicle information: 
Reg: GR-5678-24 | Capacity: 4 | Air Condition: Yes
Fare for 20km: GHS48.0
Vehicle information: 
Reg: GR-1111-24 | Capacity: 50 | Company: VIP Jeoun
Fare for 20km: GHS50.0
Vehicle information: 
Reg: GT-111-24 | Capacity: 45 | Company: VIP Jeoun | Wi-Fi available: Yes
Fare for 20km: GHS82.5

#### Question 3 – Polymorphism
EMPLOYEE INFORMATION TEST
Name: Mustapha | ID: 22345654 | Role: Salaried
Name: Ahmed | ID: 22335679 | Role: Hourly
Name: Ismail | ID: 22346436 | Role: Commission
Name: Faiz | ID: 22335546 | Role: Intern

TOTAL PAYROLL TEST
Mustapha's total payroll: GHS 3550.0
Ahmed's total payroll: GHS 275.0
Ismail's total payroll: GHS 4082.5
Faiz's total payroll: GHS 1200.0

BONUS CALCULATION TEST (USING "SALARIED")
FIRST VERSION
GHS 355.0
SECOND VERSION
GHS 887.5

EMPLOYEE DESCRIPTION TEST
Employee info: No information available on Mustapha.
Employee info: Ahmed worked 200.0 hours.
Employee info: Ismail sold a commission of GHS 82.5.
Employee info: Faiz is on a fixed amount.


#### Question 4 – Abstraction
sendAll() TEST
[SMS] Sent to 0244568979: "See you on the other side" (Cost: GHS 0.05)
[Email] Sent to rnadom001@st.ug.edu.gh: "What is your name?" (Cost: GHS 0.00)
[Push] Sent to tok_90208977408979: "My name is Raheem." (Cost: GHS 0.00)
[SMS] Sent to 0244592872: "I am writing to you to ask for..." (Cost: GHS 0.05)
[Push] failed to send: Invalid recipient 'Haruna'

scheduleAll() TEST
[SMS] Scheculed to 0244568979 at 2:30 PM
[Email] Scheduled to rnadom001@st.ug.edu.gh at 2:30 PM
[SMS] Scheculed to 0244592872 at 2:30 PM


---

### Question 1 – Encapsulation

**Why does the class have no setBalance() and no getPin()?**

The class does not provide `setBalance()` because the balance should only change through controlled operations such as deposits, withdrawals and transfers. This ensures that the rules governing the wallet are enforced.

There is no `getPin()` because the PIN is confidential and should not be exposed outside the wallet class.

**What could go wrong if balance were public?**

If balance were public, other classes could change it directly without following the wallet's validation rules. This could lead to incorrect balances, unauthorised changes and inconsistent transaction records.

### Question 2 – Inheritance

**Vehicle class hierarchy**

```text
Vehicle
  |
  |--- Trotro
  |
  |--- Taxi
  |
  |--- IntercityBus
          |
          |--- VipBus
```

**Attempt to override getRegistrationNumber() in Taxi**

Compiler error:

'getRegistrationNumber()' cannot override 'getRegistrationNumber()' in 'Vehicle'; overridden method is final.

**Explanation**

The `getRegistrationNumber()` method in `Vehicle` is declared `final`. A final method cannot be overridden by a subclass. Therefore, `Taxi` cannot provide another implementation of that method.

### Question 3 – Polymorphism

**Compile-time polymorphism**

Compile-time polymorphism is demonstrated through method overloading in the `Payroll` class. The two `calculateBonus()` methods have different parameter lists, allowing Java to select the appropriate method based on the arguments supplied.

**Runtime polymorphism**

Runtime polymorphism is demonstrated through method overriding in the employee subclasses. Different employee types provide their own implementations of methods such as `calculatePay()` and `getRole()`.

**Why does each employee display the correct role even though the array type is Employee[]?**

Although the array is declared as `Employee[]`, it contains objects of different subclasses. Java uses the actual object's type at runtime to determine which overridden method to execute. Therefore, each employee displays the correct role and calculates pay according to its own class.

### Question 4 – Abstraction

**Attempt to instantiate Notification**

Compiler error:

'Notification' is abstract; cannot be instantiated

**Explanation**

`Notification` is an abstract class. Abstract classes cannot be instantiated directly. They provide a common structure and define abstract methods that their subclasses must implement.

`Schedulable` is an interface because it defines a capability that different notification classes can implement. Classes that implement it provide their own scheduling behaviour.

### AI Tool Usage

I used ChatGPT to explain object-oriented programming concepts, clarify assignment requirements and understand error messages. I wrote and tested the Java implementations myself.
