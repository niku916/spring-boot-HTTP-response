package com.http.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "flat_expense")
public class FlatexpenseEntity {
	@Id
	private int srNo;
	private String expenseName;
	private String expenseType;
	private double ammount;
	private String paidBy;
	private LocalDate paidOn;

}
