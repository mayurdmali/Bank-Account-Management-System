package com.mm.BankAccountManagementSystem.exception;

public class InsufficientBalanceException extends RuntimeException {
	public InsufficientBalanceException(Double balance) {
		super("Insufficient Balance ! Available Balance : " + balance);
	}
}
