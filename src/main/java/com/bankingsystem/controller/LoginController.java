
package com.bankingsystem.controller;

import com.bankingsystem.database.CustomerDAO;
import com.bankingsystem.database.AccountDAO;
import com.bankingsystem.database.CustomerDAO.LoginDetails;
import com.bankingsystem.model.Customer;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Base64;

public class LoginController {

    private final CustomerDAO customerDAO;
    private final AccountDAO accountDAO;

    private static final int ITERATIONS = 120000;
    private static final int KEY_LENGTH = 256;
    private static final int SALT_LENGTH = 16;

    private final SecureRandom random = new SecureRandom();

    public LoginController() {
        this(new CustomerDAO(), new AccountDAO());
    }

    public LoginController(CustomerDAO customerDAO, AccountDAO accountDAO) {
        this.customerDAO = customerDAO;
        this.accountDAO = accountDAO;
    }

    public Customer registerCustomer(
            String customerId,
            String firstName,
            String surname,
            String address,
            String phone,
            boolean employed,
            String password) {

        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException(
                    "Password must contain at least 8 characters."
            );
        }

        Customer customer = new Customer(
                customerId, firstName, surname,
                address, phone, employed
        );

        byte[] salt = new byte[SALT_LENGTH];
        random.nextBytes(salt);

        String saltText = Base64.getEncoder().encodeToString(salt);
        String passwordHash = Base64.getEncoder().encodeToString(
                hashPassword(password, salt)
        );

        try {
            if (customerDAO.findById(customerId) != null) {
                throw new IllegalArgumentException(
                        "A customer with this ID already exists."
                );
            }

            customerDAO.create(customer, passwordHash, saltText);
            return customer;

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Could not register customer: " + e.getMessage(), e
            );
        }
    }

    public Customer login(String customerId, String password) {

        if (customerId == null || customerId.isBlank()
                || password == null || password.isBlank()) {
            return null;
        }

        try {
            LoginDetails details = customerDAO.findLoginDetails(customerId);

            if (details == null) {
                return null;
            }

            byte[] salt = Base64.getDecoder().decode(
                    details.passwordSalt()
            );

            byte[] storedHash = Base64.getDecoder().decode(
                    details.passwordHash()
            );

            byte[] enteredHash = hashPassword(password, salt);

            if (!MessageDigest.isEqual(storedHash, enteredHash)) {
                return null;
            }

            accountDAO.findByCustomer(details.customer());

            return details.customer();

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Could not log in: " + e.getMessage(), e
            );
        }
    }

    private byte[] hashPassword(String password, byte[] salt) {

        char[] passwordCharacters = password.toCharArray();

        PBEKeySpec specification = new PBEKeySpec(
                passwordCharacters, salt, ITERATIONS, KEY_LENGTH
        );

        try {
            SecretKeyFactory factory = SecretKeyFactory.getInstance(
                    "PBKDF2WithHmacSHA256"
            );

            return factory.generateSecret(specification).getEncoded();

        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(
                    "Could not process the password.", e
            );

        } finally {
            specification.clearPassword();
            Arrays.fill(passwordCharacters, '\0');
        }
    }
}
