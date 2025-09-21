package com.http.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.http.dto.FlatExpenseDto;
import com.http.entity.FlatexpenseEntity;
import com.http.repo.FlatExpenseRepo;

@Service
public class FlatExpenseService {

	@Autowired
	FlatExpenseRepo flatExpenseRepo;

	public FlatExpenseDto saveExpanse(FlatExpenseDto dto) {

		FlatexpenseEntity entity = new FlatexpenseEntity();
		entity.setSrNo(dto.getSrNo());
		entity.setExpenseName(dto.getExpenseName());
		entity.setExpenseType(dto.getExpenseType());
		entity.setAmmount(dto.getAmmount());
		entity.setPaidBy(dto.getPaidBy());
		entity.setPaidOn(dto.getPaidOn());

		FlatexpenseEntity saveFlatexpenseEntity = flatExpenseRepo.save(entity);
		FlatExpenseDto expenseDto = new FlatExpenseDto();
		expenseDto.setSrNo(saveFlatexpenseEntity.getSrNo());
		expenseDto.setExpenseName(saveFlatexpenseEntity.getExpenseName());
		expenseDto.setExpenseType(saveFlatexpenseEntity.getExpenseType());
		expenseDto.setAmmount(saveFlatexpenseEntity.getAmmount());
		expenseDto.setPaidBy(saveFlatexpenseEntity.getPaidBy());
		expenseDto.setPaidOn(saveFlatexpenseEntity.getPaidOn());

		return expenseDto;

	}

	public List<FlatExpenseDto> getAllExpenses() {
		List<FlatexpenseEntity> flatexpenseEntities = flatExpenseRepo.findAll();
		List<FlatExpenseDto> expenseDtos = new ArrayList<>();

		for (FlatexpenseEntity entity : flatexpenseEntities) {
			FlatExpenseDto dto = new FlatExpenseDto();
			dto.setSrNo(entity.getSrNo());
			dto.setExpenseName(entity.getExpenseName());
			dto.setExpenseType(entity.getExpenseType());
			dto.setAmmount(entity.getAmmount());
			dto.setPaidBy(entity.getPaidBy());
			dto.setPaidOn(entity.getPaidOn());

			expenseDtos.add(dto);
		}

		return expenseDtos;
	}

}
