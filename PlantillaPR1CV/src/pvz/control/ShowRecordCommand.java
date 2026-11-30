package pvz.control;

import pvz.logic.GameModel;
import pvz.view.GameView;
import pvz.view.Messages;

public class ShowRecordCommand extends Command {
	ShowRecordCommand() {
		this.name = Messages.COMMAND_RECORD_NAME;
		this.shortcut = Messages.COMMAND_RECORD_SHORTCUT;
		this.details = Messages.COMMAND_RECORD_DETAILS;
		this.help =  Messages.COMMAND_RECORD_HELP;
	}

	@Override
	public void execute(GameModel model, GameView view) {
		view.showMessage(Messages.RECORD.formatted(model.getLevel(), model.getRecord()));
	}
}
