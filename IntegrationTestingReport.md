Banking System

1. Introduction

Integration testing was completed to ensure that all sections of the Banking System worked correctly. It was built using Java, JavaFX and an SQLite database.

Database, customer-related, account-related (opening, depositing and withdrawing), and transaction-related functionality were tested.

2. Test Tools

Programming Language --> Java

GUI --> JavaFX

Database --> SQLite

Database Access --> JDBC

IDE --> IntelliJ IDEA

Build Tool --> Maven 3.10.2

Java Version --> JDK 27

3. Database Testing

Database tests were run in Codespaces and included:

Initialise database --> Expected: Tables are produced --> Observed: Customers, Accounts and Transactions tables were identified. Pass.

Customer details --> Expected: Customer details can be stored --> Observed: Customer details were stored. Pass.

Savings account --> Expected: Savings account can be stored --> Observed: Savings accounts were stored. Pass.

Investment account --> Expected: Investment account can be stored --> Observed: Investment accounts were stored. Pass.

Cheque account --> Expected: Cheque account can be stored --> Observed: Cheque accounts were stored. Pass.

Account balance --> Expected: An account's balance can be altered --> Observed: Account balances were successfully changed. Pass.

Transactions --> Expected: Transaction details can be stored --> Observed: Transaction details were successfully stored. Pass.

Access account balance --> Expected: Appropriate account balance can be accessed --> Observed: Account balances were successfully accessed and confirmed. Pass.

Access transactions --> Expected: Appropriate transactions can be accessed --> Observed: Transactions were successfully accessed and confirmed. Pass.

Minimum investment deposit --> Expected: Deposits under BWP500 are not accepted --> Observed: Deposits under BWP500 were not accepted for investments. Pass.

Cheque account - employment status --> Expected: Individuals without employment cannot open cheque accounts --> Observed: Individuals without employment were not permitted to open cheque accounts. Pass.

Foreign keys --> Expected: Relationships between tables are preserved --> Observed: Foreign key verification was implemented. Pass.

4. Database Structure

Following initialisation, the database was examined and shown to contain:

- Customers
- Accounts
- Transactions

The database also contains the cheque account validation trigger and transaction index. Foreign key verification was implemented.

5. Integration Testing

The Banking System comprises model, boundary, controller and database packages. Controllers link the graphical interface to the model and database components.

The project was compiled successfully using Maven. All 19 Java source files compiled without errors, and the JavaFX application opened successfully.

The following tests were completed on the application:

Demo login --> Expected: Correct details permit a user to log in --> Observed: DEMO001 logged in successfully. Pass.

Display account --> Expected: The customer's accounts can be accessed --> Observed: Savings account SAV-DEMO-001 was displayed with its correct balance. Pass.

Deposit funds --> Expected: Account balance and transaction information are updated --> Observed: A BWP100 deposit changed the savings balance from BWP1,500 to BWP1,600. Pass.

Withdraw from savings account --> Expected: Withdrawals from savings accounts are prohibited --> Observed: The withdrawal was rejected and the balance remained unchanged. Pass.

Investment minimum deposit --> Expected: Deposits under BWP500 are not accepted --> Observed: An investment account with BWP499 was rejected. Pass.

Open investment account --> Expected: An investment account can be opened with at least BWP500 --> Observed: An investment account was successfully opened with BWP500. Pass.

Investment withdrawal --> Expected: Account balance and transaction information are updated --> Observed: A BWP100 withdrawal changed the balance from BWP500 to BWP400. Pass.

Cheque account employment rule --> Expected: Unemployed customers cannot open cheque accounts --> Observed: DEMO001 was not allowed to open a cheque account. Pass.

Open cheque account --> Expected: An employed customer can open a cheque account --> Observed: DEMO008 successfully opened a cheque account after providing company details. Pass.

Cheque deposit and withdrawal --> Expected: Deposits and withdrawals update the balance --> Observed: A BWP200 deposit and BWP50 withdrawal resulted in a balance of BWP250. Pass.

Incorrect password --> Expected: Incorrect password prevents login --> Observed: Login was rejected when an incorrect password was entered. Pass.

Register customer --> Expected: Customer details can be stored --> Observed: TEST001 was registered successfully. Pass.

Login with registered customer --> Expected: A registered customer can log in --> Observed: TEST001 logged in successfully. Pass.

Monthly savings interest --> Expected: Savings accounts receive 0.05% monthly interest --> Observed: BWP0.80 interest was added to a BWP1,600 balance. Pass.

Monthly investment interest --> Expected: Investment accounts receive 5% monthly interest --> Observed: BWP50 interest was added to a BWP1,000 balance. Pass.

Prevent repeated monthly interest --> Expected: Interest cannot be applied twice in the same month --> Observed: A second application returned BWP0.00. Pass.

Save interest changes --> Expected: Updated balances are stored in the database --> Observed: Savings and investment balances were retrieved as BWP1,600.80 and BWP1,050.00. Pass.

System restart --> Expected: Previously registered customers can still log in --> Observed: TEST001 successfully logged in after restarting the application. Pass.

Example data --> Expected: Ten example customers and accounts are generated --> Observed: The sample data loader provides ten example customers and their accounts. Pass.

6. Issues

Whilst developing the Banking System, the database needed to be linked to the application so that it could be successfully initialised.

DAO classes were implemented to separate database functionality. This means that neither the graphical interface nor model classes contain database code.

In addition, passwords are hashed before storage so that they are not stored as plain text.



**AI WAS USED TO REFINE THIS REPORT AS I FELT MY FORMAT WASNT UP TO STANDARD**