package com.http.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.http.entity.FlatexpenseEntity;

public interface FlatExpenseRepo extends JpaRepository<FlatexpenseEntity, Integer>{

}
