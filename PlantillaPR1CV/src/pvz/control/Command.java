package pvz.control;
import pvz.control.exceptions.CommandExecuteException;
import pvz.control.exceptions.CommandParseException;
import pvz.logic.GameModel;
import java.util.Arrays;
import java.util.List;
import pvz.view.*;

public abstract class Command {
	private static final List<Command> AVAILABLE_COMMANDS=Arrays.asList(
			new AddPlantCommand(),
			new AddZombieCommand(),
			new AddPlantCheatCommand(),
			new CatchCommand(),
			new ListPlantsCommand(),
			new ListZombiesCommand(),
			new ResetCommand(),
			new HelpCommand(),
			new ExitCommand(),
			new UpdateCommand(),
			new ShowRecordCommand()
	);
	
	protected String name;
	protected String shortcut;
	protected String details;
	protected String help;
	
	protected String getName() {return name;}
	protected String getShortcut() {return shortcut;}
	protected String getdetails() {return details;}
	protected String getHelp() {return help;}
	
	public static Command parse(String[] commandWords) throws CommandParseException {
		String name = commandWords.length == 0 ? "" : commandWords[0];
		for (Command command : AVAILABLE_COMMANDS) {
			if (command.matchCommand(name)) {
				return command.create(commandWords);
			}
		}
		throw new CommandParseException(Messages.UNKNOWN_COMMAND);
	}
	
	boolean matchCommand(String Command) {
		return Command.equalsIgnoreCase(this.name)||Command.equalsIgnoreCase(this.shortcut);
	}
	
	public Command create(String[] words) throws CommandParseException {
		if (words.length != 1) {
			throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
		}
		return this;
	}
	
	public abstract void execute(GameModel model, GameView view) throws CommandExecuteException;
	
	public static String getAvailableCommandsHelp() {
	    StringBuilder sb = new StringBuilder();

	    sb.append(Messages.HELP_AVAILABLE_COMMANDS);
	    sb.append(Messages.LINE_SEPARATOR);

	    for (Command c : AVAILABLE_COMMANDS) {
	        sb.append(c.getdetails());
	        sb.append(Messages.HELP_DETAILS_COMMAND_HELP_SEPARATOR);
	        sb.append(c.getHelp());
	        sb.append(Messages.LINE_SEPARATOR);
	    }

	    return sb.toString();
	}
}
