package ex0812;

public class NoKidException extends Exception {
	
	static int count;
	public NoKidException() {
		super("애들은 가라");
		count++;
	}
	public NoKidException(String message) {
		super(message);
		count++;
	}
}
