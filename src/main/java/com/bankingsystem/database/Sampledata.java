
package com.bankingsystem.database;

import com.bankingsystem.model.Account;
import com.bankingsystem.model.AccountFactory;
import com.bankingsystem.model.Customer;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.sql.SQLException;
import java.util.Base64;

// Adds sample customers and accounts for testing.
public final class SampleData {

    private static final CustomerDAO customerDAO = new CustomerDAO();
    private static final AccountDAO accountDAO = new AccountDAO();

    private static final String DEMO_PASSWORD = "Bank12345";

    private static final SecureRandom random = new SecureRandom();

    private SampleData() {
    }

    public static void load() throws SQLException {

        addSavings("DEMO001", "Mpho", "Dube",
                "Broadhurst, Gaborone", "71234501",
                1500, "SAV-DEMO-001");

        addSavings("DEMO002", "Thato", "Molefe",
                "Block 8, Gaborone", "71234502",
                2500, "SAV-DEMO-002");

        addSavings("DEMO003", "Kabelo", "Phiri",
                "Tlokweng, Botswana", "71234503",
                800, "SAV-DEMO-003");

        addSavings("DEMO004", "Naledi", "Mooketsi",
                "Mogoditshane, Botswana", "71234504",
                3200, "SAV-DEMO-004");

        addInvestment("DEMO005", "Tshepo", "Kgosietsile",
                "Village, Gaborone", "71234505",
                1000, "INV-DEMO-005");

        addInvestment("DEMO006", "Boitumelo", "Modise",
                "Phase 2, Gaborone", "71234506",
                2500, "INV-DEMO-006");

        addInvestment("DEMO007", "Lesego", "Ramatlhodi",
                "Extension 12, Gaborone", "71234507",
                500, "INV-DEMO-007");

        addCheque("DEMO008", "Neo", "Sebego",
                "Phakalane, Gaborone", "71234508",
                1800, "CHQ-DEMO-008");

        addCheque("DEMO009", "Kago", "Molefe",
                "Block 6, Gaborone", "71234509",
                3500, "CHQ-DEMO-009");

        addCheque("DEMO010", "Amantle", "Tshweneyagae",
                "Kanye, Botswana", "71234510",
                1200, "CHQ-DEMO-010");
    }

    private static Customer getCustomer(
            String id,
            String firstName,
            String surname,
            String address,
            String phone,
            boolean employed) throws SQLException {

        Customer customer = customerDAO.findById(id);

        if (customer == null) {

            customer = new Customer(
                    id, firstName, surname,
                    address, phone, employed
            );

            byte[] salt = new byte[16];
            random.nextBytes(salt);

            String saltText = Base64.getEncoder()
                    .encodeToString(salt);

            String passwordHash = Base64.getEncoder()
                    .encodeToString(hashPassword(DEMO_PASSWORD, salt));

            customerDAO.create(customer, passwordHash, saltText);
        }

        return customer;
    }

    private static boolean accountExists(
            String accountNumber, Customer customer) throws SQLException {

        Account account = accountDAO.findByAccountNumber(
                accountNumber, customer
        );

        return account != null;
    }

    private static void addSavings(
            String id, String firstName, String surname,
            String address, String phone,
            double balance, String accountNumber) throws SQLException {

        Customer customer = getCustomer(
                id, firstName, surname, address, phone, false
        );

        if (!accountExists(accountNumber, customer)) {

            Account account = AccountFactory.openSavingsAccount(
                    accountNumber, balance, "Gaborone Branch", customer
            );

            accountDAO.create(account);
        }
    }

    private static void addInvestment(
            String id, String firstName, String surname,
            String address, String phone,
            double balance, String accountNumber) throws SQLException {

        Customer customer = getCustomer(
                id, firstName, surname, address, phone, false
        );

        if (!accountExists(accountNumber, customer)) {

            Account account = AccountFactory.openInvestmentAccount(
                    accountNumber, balance, "Gaborone Branch", customer
            );

            accountDAO.create(account);
        }
    }

    private static void addCheque(
            String id, String firstName, String surname,
            String address, String phone,
            double balance, String accountNumber) throws SQLException {

        Customer customer = getCustomer(
                id, firstName, surname, address, phone, true
        );

        if (!accountExists(accountNumber, customer)) {

            Account account = AccountFactory.openChequeAccount(
                    accountNumber,
                    balance,
                    "Gaborone Branch",
                    customer,
                    "Demo Company",
                    "Gaborone, Botswana"
            );

            accountDAO.create(account);
        }
    }

    private static byte[] hashPassword(String password, byte[] salt) {

        PBEKeySpec specification = new PBEKeySpec(
                password.toCharArray(), salt, 120000, 256
        );

        try {
            SecretKeyFactory factory = SecretKeyFactory.getInstance(
                    "PBKDF2WithHmacSHA256"
            );

            return factory.generateSecret(specification).getEncoded();

        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(
                    "Could not create sample passwords.", e
            );

        } finally {
            specification.clearPassword();
        }
    }
}
