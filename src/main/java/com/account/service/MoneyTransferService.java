package com.account.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.account.entity.Account;
import com.account.entity.User;
import com.account.repository.AccountRepository;
import com.account.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class MoneyTransferService {

	private final UserRepository userRepository;

	private final AccountRepository accountRepository;

	@Transactional
	public List<Account> transferMoney(String accNoSender, String accNoReciver, double amount) {
		Account SenderAccount = accountRepository.findByAccountNumber(accNoSender)
				.orElseThrow(() -> new RuntimeException("Sender Account not found"));
		

		SenderAccount.setBalance(SenderAccount.getBalance() - amount);
		accountRepository.save(SenderAccount);
		
		Account ReciverAccount = accountRepository.findByAccountNumber(accNoReciver)
				.orElseThrow(() -> new RuntimeException("Reciver Account not found"));

		if (SenderAccount.getBalance() < amount) {
			throw new RuntimeException("Insufficient balance");
		}

		ReciverAccount.setBalance(ReciverAccount.getBalance() + amount);
		
		accountRepository.save(ReciverAccount);
		return List.of(SenderAccount, ReciverAccount);
	}

}
