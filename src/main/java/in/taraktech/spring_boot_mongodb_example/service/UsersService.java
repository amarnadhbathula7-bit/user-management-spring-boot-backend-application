package in.taraktech.spring_boot_mongodb_example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.taraktech.spring_boot_mongodb_example.entity.Users;
import in.taraktech.spring_boot_mongodb_example.exception.UserNotFoundException;
import in.taraktech.spring_boot_mongodb_example.repo.UsersRepo;

@Service
public class UsersService {
	@Autowired
	private UsersRepo repo;

	public List<Users> getAllUsers() {
		return repo.findAll();
	}

	public Users createUser(Users user) {
		return repo.save(user);
	}

	public Users getUserById(String id) {
		return repo.findById(id).orElseThrow(() -> new UserNotFoundException("User not found with provided id " + id));
	}

	public Users updateUser(String id, Users updateUser) {
		Optional<Users> isUser = repo.findById(id);
		if (isUser.isPresent()) {
			Users user = isUser.get();
			user.setName(updateUser.getName());
			user.setSurename(updateUser.getSurename());
			user.setEmail(updateUser.getEmail());
			user.setProfession(updateUser.getProfession());
			return repo.save(user);
		} else {
			throw new UserNotFoundException("There is no user to update with this id "+ id);
		}
	}

	public String deleteUserById(String id) {
		Optional<Users> user = repo.findById(id);
		if (user.isPresent()) {
			repo.deleteById(id);
			return "Deleted successfully";
		} else {
			throw new UserNotFoundException("User not found to delete");
		}
	}

	public String deleteAllUsers() {
		String status = "Success";
		repo.deleteAll();
		return status;
	}

}
