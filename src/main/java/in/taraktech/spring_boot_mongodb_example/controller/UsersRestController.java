package in.taraktech.spring_boot_mongodb_example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.taraktech.spring_boot_mongodb_example.entity.Users;
import in.taraktech.spring_boot_mongodb_example.service.UsersService;


@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "http://localhost:8080")
public class UsersRestController {
	@Autowired
	private UsersService service;
	
	@GetMapping
	public ResponseEntity<List<Users>> getAllUsers(){
		return new ResponseEntity<>(service.getAllUsers(),HttpStatus.OK);
	}
	
	//@CrossOrigin(origins = "http://localhost:8080/users/update")
	@PostMapping("/save")
	public ResponseEntity<Users> createUser( @RequestBody Users user) {
		return new ResponseEntity<>(service.createUser(user),HttpStatus.CREATED); 
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Users> getUserById(@PathVariable String id){
		return new ResponseEntity<>(service.getUserById(id),HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	//@PatchMapping("/update/{id}")
	public ResponseEntity<Users> updateUser(@PathVariable String id, @RequestBody Users user){
		return new ResponseEntity<Users>(service.updateUser(id,user),HttpStatus.CREATED);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteUserById(@PathVariable String id){
		return new ResponseEntity<String>(service.deleteUserById(id),HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/all")
	public ResponseEntity<String> deleteAllUsers(){
		return new ResponseEntity<String>(service.deleteAllUsers(),HttpStatus.OK);
	}
}
