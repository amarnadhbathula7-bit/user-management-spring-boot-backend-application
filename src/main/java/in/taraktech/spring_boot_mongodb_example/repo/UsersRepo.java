package in.taraktech.spring_boot_mongodb_example.repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import in.taraktech.spring_boot_mongodb_example.entity.Users;
@Repository
public interface UsersRepo extends MongoRepository<Users, String> {
	
}
