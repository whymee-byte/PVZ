package pvz.control.exceptions;

import pvz.view.Messages;

public class NotAvailableGameObjectException extends GameException {

	public NotAvailableGameObjectException(String name) {
		super(Messages.INVALID_GAME_OBJECT.formatted(name));
	}
}
