package com.account.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.account.entity.Account;
import com.account.entity.User;
import com.account.repository.AccountRepository;
import com.account.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class AccountService {

	private final AccountRepository accrepository;
	private final UserRepository userrepository;

	public Account createAccount(Account account, int userId) {
		User existUser = userrepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
		account.setUser(existUser);
		return accrepository.save(account);
	}

	public List<Account> getAllAccounts() {
		return accrepository.findAll();
	}

	public List<Account> getAllAccountsByUserId(int userId) {
		return accrepository.findByUserId(userId);
	}
	
	
}
