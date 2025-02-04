package in.taraktech.spring_boot_mongodb_example.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class UsersGlobalException {
	@ExceptionHandler(UserAlreadyExitsException .class)
	public ResponseEntity<String> handleUserAlreadyExitsException(UserAlreadyExitsException e){
		return new ResponseEntity<String>(e.getMessage(),HttpStatus.CONFLICT);
	}
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<String> handleUserNoutFoundException(UserNotFoundException e){
		return new ResponseEntity<String>(e.getMessage(),HttpStatus.NOT_FOUND);
	}
}
