package com.example.demo.service.implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.login;
import com.example.demo.repository.loginrepository;
import com.example.demo.service.loginservice;
@Service
public class loginserviceimplementation implements loginservice {
@Autowired
loginrepository repo;


@Override
public String add_login(login l) {

	repo.save(l);
	return "successfully";
}

@Override
public String update(login l, String email) {
	login l1 = repo.findByEmail(email);
	l1.setEmail(l.getEmail());
	l1.setPassword(l.getPassword());
	l1.setAddress(l.getAddress());
	l1.setItems(l.getItems());
	repo.save(l1);
	return "Successfully Updated";

}

@Override
public String delete(String email) {
	repo.deleteByEmail(email);
	// TODO Auto-generated method stub
	// hover on error and click on create it'll redirect into repository save it
	repo.deleteByEmail(email);
	return "Successfully deleted" + email;
}

@Override
public List<login> getall_login() {
	// TODO Auto-generated method stub
	return repo.findAll();
}

@Override
public List<login> adddata(List<login> l) {
	// TODO Auto-generated method stub
	return repo.saveAll(l);
}

@Override
public login getbyemail(String email) {
	// TODO Auto-generated method stub
	return null;
}

@Override
public login getbyemail1(String email) {
	// TODO Auto-generated method stub
	return null;
}

}
