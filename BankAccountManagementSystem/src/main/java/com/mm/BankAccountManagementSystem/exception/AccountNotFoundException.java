package com.mm.BankAccountManagementSystem.exception;

public class AccountNotFoundException extends RuntimeException{
	public AccountNotFoundException(Long id) {
		super("Account not found exception: " + id);
	}
}
