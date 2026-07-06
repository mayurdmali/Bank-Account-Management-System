package com.mm.BankAccountManagementSystem.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mm.BankAccountManagementSystem.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {
	
	// Search By Holder Name
	List<Account> findByHolderNameContainingIgnoreCase(String holderName);
	
	// Search  by Account Type
	List<Account> findByAccountType(Account.AccountType accountType);
	
	// Find by Account Number
	Optional<Account> findByAccountNumber(String accountNumber);
	
	
}
