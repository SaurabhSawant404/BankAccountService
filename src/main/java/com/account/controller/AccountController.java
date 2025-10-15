package com.account.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.account.entity.Account;
import com.account.service.AccountService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RequestMapping("api/account")
@RestController
public class AccountController {
	
	private final AccountService accountService;
	
	@PostMapping("/user/{uid}")
	public ResponseEntity<Account> createAccount(@RequestBody Account account,@PathVariable int uid) {
		return new ResponseEntity<Account>(accountService.createAccount(account, uid), HttpStatus.CREATED);
	}

	@GetMapping()
	public ResponseEntity<List<Account>> getAllAccounts() {
		return ResponseEntity.ok(accountService.getAllAccounts());
	}
	
	@GetMapping("/{uid}")
	public ResponseEntity<List<Account>> getAllAccountsByUserId(@PathVariable int uid) {
		return ResponseEntity.ok(accountService.getAllAccountsByUserId(uid));
	}
}
