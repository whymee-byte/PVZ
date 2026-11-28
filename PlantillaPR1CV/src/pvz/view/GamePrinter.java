package pvz.view;

import static pvz.view.Messages.PROMPT;
import static pvz.view.Messages.debug;
import static pvz.view.Messages.error;
import utils.StringUtils;

import pvz.logic.GameStatus;
import utils.Position;

import java.util.Scanner;

public class GamePrinter implements GameView {

	private static final String SPACE = " ";
	
	private static final String CELL_BORDER_CHAR = "─";

	private static final String VERTICAL_DELIMITER = "|";

	private static final String NEW_LINE = System.lineSeparator();

	private static final int MARGIN_SIZE = 2;
	
	private static final String MARGIN = StringUtils.repeat(SPACE, MARGIN_SIZE);

	private static final int CELL_SIZE = 12;

	private static final String CELL_BORDER = StringUtils.repeat(CELL_BORDER_CHAR, CELL_SIZE);

	private static final String ROW_BORDER = SPACE + StringUtils.repeat(CELL_BORDER + SPACE, GameStatus.NUM_COLS);

	private static final String INDENTED_ROW_BORDER = String.format("%n%s%s%n", MARGIN, ROW_BORDER);

	private GameStatus game;
	private Scanner scanner;

	public GamePrinter(GameStatus game) {
		this.game = game;
		this.scanner = new Scanner(System.in);
	}

	private String getInfo() {
		StringBuilder buffer = new StringBuilder();
		buffer.append(String.format(Messages.NUMBER_OF_CYCLES, game.getCycles()));
		buffer.append(String.format(Messages.NUMBER_OF_COINS, game.getCoins()));
		buffer.append(String.format(Messages.REMAINING_ZOMBIES, game.getRemainingZombies()));
		buffer.append(String.format(Messages.GENERATED_SUNS, game.generatedSuns()));
		buffer.append(String.format(Messages.CAUGHT_SUNS, game.getCaughtSuns()));
		buffer.append(String.format("Score: %d%n", game.getScore()));
		return buffer.toString();
	}

	@Override
	public void showGame() {
		StringBuilder str = new StringBuilder();

		// Game Status
		str.append(getInfo());

		// Paint game board
		str.append(INDENTED_ROW_BORDER);

		for (int row = 0; row < GameStatus.NUM_ROWS; row++) {
			str.append(MARGIN).append(VERTICAL_DELIMITER);
			for (int col = 0; col < GameStatus.NUM_COLS; col++) {
				str.append(StringUtils.centre(game.positionToString(new Position(row, col)), CELL_SIZE)).append(VERTICAL_DELIMITER);
			}
			str.append(INDENTED_ROW_BORDER);
		}

		System.out.println(str);
	}

	@Override
	public void showEndMessage() {
		StringBuilder buffer = new StringBuilder(Messages.GAME_OVER);
		buffer.append(NEW_LINE);
		if(game.playerQuits()) {
			buffer.append(Messages.PLAYER_QUITS);
		} else if(game.zombiesWin()) {
			buffer.append(Messages.ZOMBIES_WIN);
		} else if(game.playerWins()) {
			buffer.append(Messages.PLAYER_WINS);
			buffer.append("Total score: %d%n"+game.getScore());
		}
		System.out.println(buffer);
	}

	@Override
	public void showError(String message) {
		System.out.println(error(message));
	}

	@Override
	public void showMessage(String message) {
		System.out.println(message);
	}

	@Override
	public String[] getPrompt() {
		System.out.print(PROMPT);
		String line = scanner.nextLine();
		String[] words = line.toLowerCase().trim().split("\\s+");

		System.out.println(debug(line));

		return words;
	}
}