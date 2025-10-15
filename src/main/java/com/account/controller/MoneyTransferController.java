package com.account.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.account.dto.TransferDto;
import com.account.entity.Account;
import com.account.service.MoneyTransferService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RequestMapping("/api/transfer")
@RestController
public class MoneyTransferController {

	private final MoneyTransferService transferService;

	@PutMapping
	public ResponseEntity<List<Account>> transferMoney(@RequestBody TransferDto dto) {
		System.out.println(dto);
		return ResponseEntity
				.ok(transferService.transferMoney(dto.getSenderAccNo(), dto.getReciverAccNo(), dto.getAmount()));
	}
}
