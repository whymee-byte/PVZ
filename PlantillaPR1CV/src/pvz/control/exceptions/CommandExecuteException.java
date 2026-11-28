package pvz.control.exceptions;

public class CommandExecuteException extends GameException {

	public CommandExecuteException(String Messages) {
		super(Messages);
		// TODO Auto-generated constructor stub
	}
	public CommandExecuteException(Throwable causa) {
	    super(causa.getMessage(), causa);
	}

}
