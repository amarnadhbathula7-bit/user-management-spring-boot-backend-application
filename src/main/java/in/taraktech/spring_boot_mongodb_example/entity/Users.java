package in.taraktech.spring_boot_mongodb_example.entity;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import com.mongodb.lang.NonNull;

import lombok.Data;

@Data
@Document(collection = "users")
public class Users {
	@Id
	private String id;
	private String name;
	private String surename;
	private String avatar;
	@Indexed(unique = true)
	@NonNull
	private String email;
	private String password;
	private String profession;
}
