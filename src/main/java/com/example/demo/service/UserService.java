package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.UserEntity;
import com.example.demo.repo.UserRepo;
import java.util.List;

@Service
public class UserService {

		@Autowired
		private UserRepo repo;
		
		
		public UserEntity addstudent(UserEntity entity) {
			
			return repo.save(entity);
		}
		
			
		public List<UserEntity> listData(){
			return repo.findAll();
		}


		public UserEntity updateValue(long id, UserEntity user) {
			
			UserEntity newuser = repo.findById(id).orElse(null); 
			
			if(newuser != null) {
				newuser.setName(user.getName());
				newuser.setMark(user.getMark());
				
				return repo.save(newuser);
			}
			return null;
			
		}
		
		public String deletedata(long id) {
			
			repo.deleteById(id);
			
			return "delete successfully";
		}
		
	
}
