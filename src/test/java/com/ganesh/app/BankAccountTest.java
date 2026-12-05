package com.ganesh.app;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {
    private BankAccount account;

    @BeforeEach
    void setUp() {
        account = new BankAccount("ACC-1001", "Ganesh", 1000.0);
    }

    @Test
    void testInitialBalance() {
        assertEquals(1000.0, account.getBalance());
        assertEquals("ACC-1001", account.getAccountNumber());
        assertEquals("Ganesh", account.getHolderName());
    }

    @Test
    void testDepositIncreasesBalance() {
        account.deposit(500.0);
        assertEquals(1500.0, account.getBalance());
    }

    @Test
    void testWithdrawDecreasesBalance() {
        account.withdraw(400.0);
        assertEquals(600.0, account.getBalance());
    }

    @Test
    void testWithdrawInsufficientFundsThrowsException() {
        assertThrows(IllegalStateException.class, () -> account.withdraw(2000.0));
    }

    @Test
    void testNegativeDepositThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-100.0));
    }
}
