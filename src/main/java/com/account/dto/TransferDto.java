package com.account.dto;

import lombok.Data;

@Data
public class TransferDto {

	private String senderAccNo;

	private String reciverAccNo;

	private double amount;
}
