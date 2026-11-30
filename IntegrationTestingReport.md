 Banking System

 1. Introduction

Integration testing was used to ensure that all sections of the Banking System worked correctly. It was built using Java, JavaFX and an SQLite database.

Database, along with customer related, account related (opening, depositing and withdrawing), and transaction related functionality were all tested.

 2. Test Tools

| Component | Technology |
|---|---|
| Programming Language | Java |
| GUI | JavaFX |
| Database | SQLite |
| Database Access | JDBC |
| IDE | GitHub Codespaces |
| Build Tool | Maven |

 3. Database Testing

Tests were run in Codespaces and include:

| Test | Expected Outcome | Observed Outcome |
|---|---|---|
| Initialise database | Tables are produced | Customers, Accounts and Transactions tables were identified. Pass. |
| Customer details | Customer details can be stored | Customer details were stored. Pass. |
| Savings account | Savings account can be stored | Savings accounts were stored. Pass. |
| Investment account | Investment account can be stored | Investment accounts were stored. Pass. |
| Cheque account | Cheque account can be stored | Cheque accounts were stored. Pass. |
| Account balance | An account’s balance can be altered | Account balances were successfully changed. Pass. |
| Transactions | Transaction details can be stored | Transaction details were successfully stored. Pass. |
| Access account balance | Appropriate account balance can be accessed | Account balances were successfully accessed and confirmed. Pass. |
| Access transactions | Appropriate transactions can be accessed | Transactions were successfully accessed and confirmed. Pass. |
| Minimum investment deposit | Deposits under BWP500 are not accepted | Deposits under BWP500 were not accepted for investments. Pass. |
| Cheque account - employment status | Individuals without employment cannot open cheque accounts | Individuals without employment were not permitted to open cheque accounts. Pass. |
| Foreign keys | Relationships between tables are preserved | Foreign key verification was implemented. Pass. |

 4. Database Structure

Following initialisation, the database was examined and shown to contain:

- Customers
- Accounts
- Transactions

Plus the cheque account validation trigger and transaction index. Foreign key verification was also implemented.

 5. Integration Testing

Having tested the database, it was confirmed that customer, account and transaction details can both be stored and accessed.

The Banking System comprises of model, boundary, controller and database packages. Controllers are used to link the graphical interface to the model and database components.

Further testing is required on the most recent version of the JavaFX application to confirm that all sections of the system can integrate effectively.

| Test | Expected Outcome | Observed Outcome |
|---|---|---|
| Register customer - Customer details can be stored | Yet to be tested |
| Login - Correct details permit a user to login | Yet to be tested |
| Incorrect password - Incorrect password prevents login | Yet to be tested |
| Open account - An account can be stored and viewed | Yet to be tested |
| Deposit funds - Account balance and transaction information are updated | Yet to be tested |
| Withdraw funds - Account balance and transaction information are updated | Yet to be tested |
| Withdraw from savings account - Withdrawals from savings accounts are prohibited | Yet to be tested |
| Monthly interest - Interest is added monthly | Yet to be tested |
| System re-start - Previously registered customer accounts can be accessed | Yet to be tested |
| Example data - Ten example customers and accounts are generated | Yet to be tested |

 6. Issues

Whilst developing the Banking System, the database needed to be linked to the application so that it could be successfully initiated.

DAO classes were implemented in order to isolate database functionality. This means that neither the graphical interface nor model classes contain database code.

In addition, passwords are encrypted prior to storage so that they are not simply held in plain text.