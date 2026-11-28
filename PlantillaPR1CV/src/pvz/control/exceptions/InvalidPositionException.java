package pvz.control.exceptions;

import pvz.view.Messages;
import utils.Position;

public class InvalidPositionException extends GameException {

	private final Position position;

	public InvalidPositionException(Position position) {
		super(Messages.INVALID_POSITION + " " + position);
		this.position = position;
	}

	public Position getPosition() {
		return position;
	}
}
