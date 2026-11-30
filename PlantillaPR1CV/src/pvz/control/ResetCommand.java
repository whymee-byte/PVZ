package pvz.control;

import pvz.control.exceptions.*;
import pvz.logic.GameModel;
import pvz.view.*;

public class ResetCommand extends Command{
	private Level level;
	private long seed;
	public ResetCommand() {
	    this.name = Messages.COMMAND_RESET_NAME;
	    this.shortcut = Messages.COMMAND_RESET_SHORTCUT;
	    this.details = Messages.COMMAND_RESET_DETAILS;
	    this.help = Messages.COMMAND_RESET_HELP;
	}
	public ResetCommand(Level difficulty,long seed) {
		this();
		this.level=difficulty;
		this.seed=seed;
	}
	
	@Override
	public Command create(String[]argumentos) throws CommandParseException{
		if(argumentos.length==1)return this;
		if(argumentos.length!=3)throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
		Level level=Level.valueOfIgnoreCase(argumentos[1]);
		if(level ==null) {
			throw new CommandParseException(Messages.ALLOWED_LEVELS);
		}
		try {
			long seed=Long.parseLong(argumentos[2]);
			return  new ResetCommand(level,seed);
		} catch(NumberFormatException ex) {
			throw new CommandParseException(Messages.SEED_NOT_A_NUMBER, ex);
		}
	}
	
	@Override
	public void execute(GameModel model, GameView view) throws CommandExecuteException{
		if(level==null) {
			try {
				model.reset();
			}catch(RecordException e) {
				throw new CommandExecuteException(e);
			}
		} else {
			try {
				model.reset(level, seed);
			}catch(RecordException e) {
				throw new CommandExecuteException(e);
			}
		}
		view.showGame();
	}
}
