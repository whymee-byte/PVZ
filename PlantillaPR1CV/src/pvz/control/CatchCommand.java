package pvz.control;

import pvz.control.exceptions.CommandExecuteException;
import pvz.control.exceptions.CommandParseException;
import pvz.control.exceptions.GameException;
import pvz.logic.GameModel;
import pvz.view.GameView;
import pvz.view.Messages;
import utils.Position;

public class CatchCommand extends Command {
	private Position position;
	
	public CatchCommand() {
		this.name = Messages.COMMAND_CATCH_NAME;
		this.shortcut = Messages.COMMAND_CATCH_SHORTCUT;
		this.details = Messages.COMMAND_CATCH_DETAILS;
		this.help = Messages.COMMAND_CATCH_HELP;
	}
	
	public CatchCommand(int row,int col) {
		this();
		this.position=new Position(row,col);
	}
	
	@Override
	public Command create(String[] argumentos) throws CommandParseException {
		if (argumentos.length != 3) {
			throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
		}
		try {
			int row=Integer.parseInt(argumentos[2]);
			int col=Integer.parseInt(argumentos[1]);
			return new CatchCommand(row,col);
		} catch(NumberFormatException e) {
			throw new CommandParseException((Messages.INVALID_POSITION + " (%s, %s)").formatted(argumentos[1], argumentos[2]), e);
		}
	}
	
	@Override
	public void execute(GameModel model, GameView view) throws CommandExecuteException {
		try {
			model.catchObject(position);
			view.showGame();
		}catch(GameException e) {
			throw new CommandExecuteException(e);
		}
	}
}
