package com.http.dto;

import java.time.LocalDate;

import lombok.Data;
@Data
public class FlatExpenseDto {
	private int srNo;
	private String expenseName;
	private String expenseType;
	private double ammount;
	private String paidBy;
	private LocalDate paidOn;

}
