package pvz.control;

import pvz.control.exceptions.CommandParseException;
import pvz.logic.GameModel;
import pvz.view.GameView;
import pvz.view.Messages;

public class UpdateCommand extends Command {
	UpdateCommand(){
		this.name = Messages.COMMAND_UPDATE_NAME;
		this.shortcut = Messages.COMMAND_UPDATE_SHORTCUT;
		this.details = Messages.COMMAND_UPDATE_DETAILS;
		this.help =  Messages.COMMAND_UPDATE_HELP;
	}
	
	@Override
	boolean matchCommand(String word) {
	    return word.isEmpty() || super.matchCommand(word);
	}
	
	@Override
	public Command create(String[] words) throws CommandParseException {
		return words.length == 0 ? this : super.create(words);
	}

	@Override
	public void execute(GameModel model, GameView view) {
		model.update();
		view.showGame();
	}
}
