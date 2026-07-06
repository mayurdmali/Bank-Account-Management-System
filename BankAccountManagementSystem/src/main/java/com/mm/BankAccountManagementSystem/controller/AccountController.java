package com.mm.BankAccountManagementSystem.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mm.BankAccountManagementSystem.entity.Account;
import com.mm.BankAccountManagementSystem.service.AccountService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/accounts")
public class AccountController {
	
	@Autowired
	private AccountService accountService;
	
	// create account
	@PostMapping
	public ResponseEntity<Account>  createAccount(@Valid @RequestBody  Account account){
		return ResponseEntity.status(HttpStatus.CREATED).body(accountService.createAccount(account));
		
	}
	
	// get all accounts
	@GetMapping("/getall")
	public ResponseEntity<List<Account>> getAllAcoounts(){
		return ResponseEntity.ok(accountService.getAllAccounts());
	}
	
	// Get account by id
    @GetMapping("/{id}")
    public ResponseEntity<Account> getAccountById(@PathVariable Long id) {
        return ResponseEntity.ok(accountService.getAccountById(id));
    }
    
    // Deposit money
    @PutMapping("/{id}/deposit")
    public ResponseEntity<Account> deposit(@PathVariable Long id, @RequestBody Map<String, Double> request) {
        Double amount = request.get("amount");
        return ResponseEntity.ok(accountService.deposit(id, amount));
    }
    
    // Withdraw money
    @PutMapping("/{id}/withdraw")
    public ResponseEntity<Account> withdraw(@PathVariable Long id, @RequestBody Map<String, Double> request) {
        Double amount = request.get("amount");
        return ResponseEntity.ok(accountService.withdraw(id, amount));
    }
    
    // Transfer money
    @PutMapping("/transfer")
    public ResponseEntity<String> transfer(@RequestBody Map<String, Object> request) {
        Long fromId = Long.valueOf(request.get("fromId").toString());
        Long toId = Long.valueOf(request.get("toId").toString());
        Double amount = Double.valueOf(request.get("amount").toString());
        return ResponseEntity.ok(accountService.transfer(fromId, toId, amount));
    }
    
    // Delete account
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAccount(@PathVariable Long id) {
        return ResponseEntity.ok(accountService.deleteAccount(id));
    }

    // Search by name
    @GetMapping("/search/name")
    public ResponseEntity<List<Account>> searchByName(@RequestParam String name) {
        return ResponseEntity.ok(accountService.searchByName(name));
    }
    
    // Search by account type
    @GetMapping("/search/type")
    public ResponseEntity<List<Account>> searchByAccountType(@RequestParam String accountType) {
        return ResponseEntity.ok(accountService.searchByAccountType(accountType));
    }
	
	
}
