package pvz.control.exceptions;

public class CommandParseException extends GameException {

	public CommandParseException(String Messages) {
		super(Messages);
		// TODO Auto-generated constructor stub
	}
	public CommandParseException(String messages,Throwable error) {
		super(messages,error);
	}

}
