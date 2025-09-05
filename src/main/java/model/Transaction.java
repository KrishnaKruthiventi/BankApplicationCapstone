package model;

import java.time.LocalDateTime;

public class Transaction {
	
	private String transactionId;
	private long accountNumber;
	private String type;
	private double amount;
	private LocalDateTime timestamp;
	private String relatedAccount;
	
	
	public Transaction(String transactionId, long accountNumber, String type, double amount, LocalDateTime timestamp,
			String relatedAccount) {
		this.transactionId = transactionId;
		this.accountNumber = accountNumber;
		this.type = type;
		this.amount = amount;
		this.timestamp = timestamp;
		this.relatedAccount = relatedAccount;
	}


	public String getTransactionId() {
		return transactionId;
	}


	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}


	public long getAccountNumber() {
		return accountNumber;
	}


	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}


	public String getType() {
		return type;
	}


	public void setType(String type) {
		this.type = type;
	}


	public double getAmount() {
		return amount;
	}


	public void setAmount(double amount) {
		this.amount = amount;
	}


	public LocalDateTime getTimestamp() {
		return timestamp;
	}


	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}


	public String getRelatedAccount() {
		return relatedAccount;
	}


	public void setRelatedAccount(String relatedAccount) {
		this.relatedAccount = relatedAccount;
	}
	
	
	
	
}
