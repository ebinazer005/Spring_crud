package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.CrudTestApplication;
import com.example.demo.entity.UserEntity;
import com.example.demo.service.UserService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("api/v1")
public class UserController {

  
		@Autowired
		UserService service;
		


		@PostMapping("/insert")
		public UserEntity insertValue(@RequestBody UserEntity user ) {
			
			return service.addstudent(user);
		}
		
		@GetMapping("/listData")
		public List<UserEntity> getMethodName() {
			return service.listData();
		}
		
			
		@PutMapping("/{id}")
		public UserEntity updateuser(@PathVariable long id , @RequestBody UserEntity user)  {
			
			return service.updateValue(id, user);
		}
		
		@DeleteMapping("/{id}")
			
		public String deleteData(@PathVariable long id) {
			return service.deletedata(id);
		}
		
}
