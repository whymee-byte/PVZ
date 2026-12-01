package pvz.control;

import pvz.control.exceptions.GameException;
import pvz.control.exceptions.RecordException;
import pvz.logic.Game;
import pvz.logic.GameModel;
import pvz.view.GamePrinter;
import pvz.view.GameView;


public class Controller {

	private final GameModel game;
	private final GameView view;

	public Controller(Game game) {
		this.view = new GamePrinter(game);
		//try {
			this.game = game;
		//} catch (RecordException e) {
		//	view.showError(e.getMessage());
		//}
	}
	
	public void run() {
		view.showGame();
		while (!game.hasGameFinished()) {
			try {
				Command command = Command.parse(view.getPrompt());
				command.execute(game, view);
			} catch (GameException e) {
				view.showError(e.getMessage());
			}
		}
		view.showEndMessage();
	}
}