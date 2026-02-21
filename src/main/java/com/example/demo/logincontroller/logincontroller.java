package com.example.demo.logincontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.login;
import com.example.demo.service.loginservice;

@RestController
	@RequestMapping("/api/v1")
	public class logincontroller {
		@Autowired
		loginservice services;
		
		@PostMapping("/add_login")
		public String add_login(@RequestBody login l) {
			return services.add_login(l);
		}
		
		@GetMapping("/getall_login")
		public List<login>getall_login(){
			return services.getall_login();
		}
		@DeleteMapping("/login/{email}")
		public String delete(@PathVariable String email) {
			return services.delete(email);
		}
		@GetMapping("/logindata/{email}")
		public login getbyemail(@PathVariable String email) {
			return services.getbyemail(email);
		}
		@PutMapping("/loginupdate/{email}")
		public String update(@RequestBody login l,@PathVariable String email) {
			return services.update(l, email);
		}
		@PostMapping("/logins")
		public List<login>adddata(@RequestBody List<login>l){
			return services.adddata(l);
		}
		

	}


