
package com.bankingsystem.controller;

import com.bankingsystem.database.AccountDAO;
import com.bankingsystem.database.TransactionDAO;
import com.bankingsystem.model.Account;
import com.bankingsystem.model.AccountFactory;
import com.bankingsystem.model.Customer;
import com.bankingsystem.model.SavingAccount;
import com.bankingsystem.model.InvestementAccount;
import com.bankingsystem.model.ChequeAccount;
import com.bankingsystem.model.Transaction;

import java.sql.SQLException;
import java.util.List;

public class AccountController {

    private final AccountDAO accountDAO;
    private final TransactionDAO transactionDAO;

    public AccountController() {
        this(new AccountDAO(), new TransactionDAO());
    }

    public AccountController(
            AccountDAO accountDAO, TransactionDAO transactionDAO) {
        this.accountDAO = accountDAO;
        this.transactionDAO = transactionDAO;
    }

    public SavingAccount openSavingsAccount(
            String number, double balance, String branch, Customer customer) {

        SavingAccount account = AccountFactory.openSavingsAccount(
                number, balance, branch, customer
        );

        saveNewAccount(account);
        return account;
    }

    public InvestementAccount openInvestmentAccount(
            String number, double balance, String branch, Customer customer) {

        InvestementAccount account = AccountFactory.openInvestmentAccount(
                number, balance, branch, customer
        );

        saveNewAccount(account);
        return account;
    }

    public ChequeAccount openChequeAccount(
            String number, double balance, String branch, Customer customer,
            String companyName, String companyAddress) {

        ChequeAccount account = AccountFactory.openChequeAccount(
                number, balance, branch, customer, companyName, companyAddress
        );

        saveNewAccount(account);
        return account;
    }

    private void saveNewAccount(Account account) {
        try {
            accountDAO.create(account);
        } catch (SQLException e) {
            throw new IllegalStateException("Could not save account.", e);
        }
    }

    public void deposit(Account account, double amount) {
        deposit(account, amount, "Deposit");
    }

    public void deposit(Account account, double amount, String description) {

        checkAccount(account);

        int oldCount = account.getTransactions().size();

        account.deposit(amount, description);

        saveChanges(account, oldCount);
    }

    public void withdraw(Account account, double amount) {

        checkAccount(account);

        int oldCount = account.getTransactions().size();

        account.withdraw(amount);

        saveChanges(account, oldCount);
    }

    public double applyMonthlyInterest(Account account) {

        checkAccount(account);

        int oldCount = account.getTransactions().size();

        double interest = account.calculateMonthlyInterest();

        saveChanges(account, oldCount);

        return interest;
    }

    public double applyMonthlyInterest(List<Account> accounts) {

        double total = 0;

        for (Account account : accounts) {
            total += applyMonthlyInterest(account);
        }

        return total;
    }

    private void saveChanges(Account account, int oldCount) {

        List<Transaction> all = account.getTransactions();
        List<Transaction> newTransactions = all.subList(oldCount, all.size());

        try {
            if (!accountDAO.update(account, newTransactions)) {
                throw new IllegalStateException(
                        "Account was not found in the database."
                );
            }
        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Could not save account changes.", e
            );
        }
    }

    public List<Transaction> getTransactionHistory(Account account) {

        checkAccount(account);

        try {
            return transactionDAO.findByAccountNumber(
                    account.getAccountNumber()
            );
        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Could not retrieve transaction history.", e
            );
        }
    }

    private void checkAccount(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account is required.");
        }
    }
}
