package in.taraktech.spring_boot_mongodb_example.entity;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

@Data
@Document(collection = "users")
public class Users {
	@Id
	private String id;
	private String name;
	private String surename;
	private String email;
	private String profession;
}
