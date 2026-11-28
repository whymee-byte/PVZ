package pvz.control.exceptions;

public class GameException extends Exception{
	public GameException(String Messages) {
		super(Messages);
	}
	public GameException(String messages,Throwable causa) {
		super(messages,causa);
	}
}
