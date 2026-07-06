package com.mm.BankAccountManagementSystem.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Account {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
//	@NotNull(message="Account Number cannot be null")
	@Column(unique = true)
	private String accountNumber;
	
	@NotNull(message="Holder name cannot be null")
	@Size(min=2, max= 50, message="Name must be 2 and 50 characters")
	private String holderName;
	
	
	@Min(value=0, message="Balance cannot be negative")
	private double balance;
	
	@NotNull(message="Account Type cannot be null")
	@Enumerated(EnumType.STRING)
	private AccountType accountType;
	
	public enum AccountType{
		SAVINGS, CURRENT
	}
	
	
}
