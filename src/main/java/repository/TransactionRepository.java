package repository;

import java.util.ArrayList;
import java.util.List;

import model.Transaction;

public class TransactionRepository {
	
	private List<Transaction> transactions;
	
	public TransactionRepository() {
		this.transactions = new ArrayList<>();
	}
}
