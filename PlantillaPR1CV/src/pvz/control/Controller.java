package pvz.control;

import pvz.control.exceptions.GameException;
import pvz.logic.Game;
import pvz.logic.GameModel;
import pvz.view.GamePrinter;
import pvz.view.GameView;


public class Controller {

	private final GameModel game;
	private final GameView view;

	public Controller(Game game) {
		this.game = game;
		this.view = new GamePrinter(game);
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