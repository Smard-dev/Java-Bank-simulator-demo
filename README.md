# 🏦 Simple Java Bank Simulator: Financial Logic and OOP Implementation

This is a minimal Java console banking project developed to practically demonstrate core **Object-Oriented Programming (OOP)** principles, focusing on **managing distinct logical rules** for each account type.

### 🛠️ Technical Concepts and Structural Tools

The project is built upon the following principles:
* **Inheritance**
* **Polymorphism**
* **Method Overriding**
* **Flow Control** using loops and return mechanisms.

### 💳 Account Overview and General Capabilities

The simulator supports four distinct bank account types:
1.  **BusinessAccount**
2.  **SavingsAccount**
3.  **CurrentAccount**
4.  **LoanAccount**

#### Core Capabilities of All Accounts

Every account inherently supports these operations:
* **Deposit**
* **Withdrawal**
* **Show Inventory** (Check Balance)

#### Core Logic Fine-Tuning

The following financial logics are integrated into the core operations:
* **Transaction Fee Deduction:** Application of different withdrawal fees based on the account type.
* **Minimum Balance Requirement:** Imposing restrictions or penalties if a withdrawal causes the balance to fall below a certain threshold (e.g., 15,000 units).
* **Withdrawal Limit:** Enforcement of a maximum transaction amount in specific account types.

#### Distinctive Features and Specific Logic

The following logics are implemented specifically for their respective accounts:
* **BusinessAccount:** Features a unique **Withdrawal Fee Formula** compared to general accounts.
* **SavingsAccount:** Includes a dedicated method to calculate and apply **Profit** (interest) to the balance.
* **CurrentAccount:** Enforces a **maximum daily withdrawal limit** (10 million units) per transaction.
* **LoanAccount:** Has the functionality to apply for a **Loan** (using a custom formula) and a separate method for **Installment Payments**.

### 🧠 Project Challenge: Managing Detail and Flow Control

The main challenge in this project was not just implementing OOP concepts, but rather the **precise management of financial details** and the design of the user **Flow Control**. Ensuring the accurate execution of each of the fine-tuned logics above, and seamlessly guiding the user through the menu, required a clean flow structure. This was resolved by designing the **`startBankSimulator`** method as the core flow manager and intelligently passing the account object to the iterative **`performAccountOperations`** method.

### ⚙️ How to Run
1.  Clone or download the repository files.
2.  Run the **`Main.java`** file to start the application.
