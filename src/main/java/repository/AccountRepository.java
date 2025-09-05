package repository;

import java.util.HashMap;
import java.util.Map;

import model.Account;

public class AccountRepository {
	
	private Map<String, Account> accounts;
	
	public AccountRepository() {
		this.accounts = new HashMap<String, Account>();
	}
}
