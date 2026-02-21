package com.example.demo.service;

import java.util.List;

import com.example.demo.model.login;

public interface loginservice {
public String add_login(login l);
public String update(login l,String email);
public String delete(String email);
List<login>getall_login();
List<login>adddata(List<login>l);
public login getbyemail1(String email);
public login getbyemail(String email);


}
