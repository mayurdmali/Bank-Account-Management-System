package com.mm.BankAccountManagementSystem.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mm.BankAccountManagementSystem.entity.Account;
import com.mm.BankAccountManagementSystem.exception.AccountNotFoundException;
import com.mm.BankAccountManagementSystem.exception.InsufficientBalanceException;
import com.mm.BankAccountManagementSystem.repository.AccountRepository;

@Service
public class AccountService {
	
	@Autowired
	private AccountRepository accountRepository;
	
	// Create account
	public Account createAccount(Account account) {
		account.setAccountNumber(UUID.randomUUID().toString().substring(0,10).toUpperCase());
		return accountRepository.save(account);
	}
	
	// get all accounts
	public List<Account> getAllAccounts(){
		return accountRepository.findAll();
	}
	
	// Get account by id
    public Account getAccountById(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(id));
    }
	
	// Deposit Money
	public Account deposit(Long id, Double amount) {
		Account account = getAccountById(id);
		account.setBalance(account.getBalance() + amount);
		return accountRepository.save(account);
	}
	
	// withdraw money
	public Account withdraw(Long id, Double amount) {
        Account account = getAccountById(id);

        // Check sufficient balance
        if (account.getBalance() < amount) {
            throw new InsufficientBalanceException(account.getBalance());
        }

        account.setBalance(account.getBalance() - amount);
        return accountRepository.save(account);
    }
	
	// Transfer money
    public String transfer(Long fromId, Long toId, Double amount) {
        Account fromAccount = getAccountById(fromId);
        Account toAccount = getAccountById(toId);

        // Check sufficient balance
        if (fromAccount.getBalance() < amount) {
            throw new InsufficientBalanceException(fromAccount.getBalance());
        }

        fromAccount.setBalance(fromAccount.getBalance() - amount);
        toAccount.setBalance(toAccount.getBalance() + amount);

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        return "Transfer successful! " + amount + " transferred from "
                + fromAccount.getHolderName() + " to " + toAccount.getHolderName();
    }
    
 // Delete account
    public String deleteAccount(Long id) {
        getAccountById(id); // throws exception if not found
        accountRepository.deleteById(id);
        return "Account deleted successfully!";
    }

    // Search by name
    public List<Account> searchByName(String name) {
        return accountRepository.findByHolderNameContainingIgnoreCase(name);
    }

    // Search by account type
    public List<Account> searchByAccountType(String accountType) {
        return accountRepository.findByAccountType(Account.AccountType.valueOf(accountType.toUpperCase()));
    }
	
	
	
}
