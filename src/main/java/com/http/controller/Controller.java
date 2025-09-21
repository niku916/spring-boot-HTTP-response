package com.http.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.http.dto.FlatExpenseDto;
import com.http.service.FlatExpenseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
public class Controller {

	@Autowired
	FlatExpenseService flatExpenseService;

	@PostMapping("/add/flat/expense")
	public ResponseEntity<FlatExpenseDto> addFlatExpense(@RequestBody FlatExpenseDto dto) {

		FlatExpenseDto saveExpanse = flatExpenseService.saveExpanse(dto);

		return ResponseEntity.ok(saveExpanse);

	}

	@GetMapping("/all/expenses")
	public ResponseEntity<List<FlatExpenseDto>> getMethodName() {

		List<FlatExpenseDto> allExpenses = flatExpenseService.getAllExpenses();
		return ResponseEntity.ok(allExpenses);
	}

}
