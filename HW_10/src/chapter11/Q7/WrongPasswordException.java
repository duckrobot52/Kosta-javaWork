package chapter11.Q7;

public class WrongPasswordException extends Exception{
	public WrongPasswordException() {}
	public WrongPasswordException(String message) {
		
		super(message);
	}
	
}
