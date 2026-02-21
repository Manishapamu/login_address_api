package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.login;

public interface loginrepository extends JpaRepository<login, Long> {

	void deleteByEmail(String email);
	login findByEmail(String email);

}
