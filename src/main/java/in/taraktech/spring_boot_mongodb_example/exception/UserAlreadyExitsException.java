package in.taraktech.spring_boot_mongodb_example.exception;

public class UserAlreadyExitsException extends RuntimeException{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public UserAlreadyExitsException(String msg) {
		super(msg);
	}
}
