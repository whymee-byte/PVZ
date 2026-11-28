package pvz.control;

import pvz.control.exceptions.*;
import pvz.logic.GameModel;
import pvz.view.GameView;
import pvz.view.Messages;
import utils.Position;

public class AddPlantCommand extends Command{
	private String plantName;
	private Position position;
	public AddPlantCommand() {
		this.name=Messages.COMMAND_ADD_PLANT_NAME;
		this.shortcut=Messages.COMMAND_ADD_PLANT_SHORTCUT;
		this.details=Messages.COMMAND_ADD_PLANT_DETAILS;
		this.help= Messages.COMMAND_ADD_PLANT_HELP;
	}
	
	public AddPlantCommand(String args,int c,int r) {
		this.name=Messages.COMMAND_ADD_PLANT_NAME;
		this.shortcut=Messages.COMMAND_ADD_PLANT_SHORTCUT;
		this.details=Messages.COMMAND_ADD_PLANT_DETAILS;
		this.help= Messages.COMMAND_ADD_PLANT_HELP;
		this.plantName=args;
		this.position=new Position(r,c);
	}
	
	public Command create(String[] argumentos) throws CommandParseException {
		if(argumentos.length!=4 )throw new CommandParseException(Messages.COMMAND_PARAMETERS_MISSING);
		try {
			int col=Integer.parseInt(argumentos[2]);
			int row=Integer.parseInt(argumentos[3]);
			return new AddPlantCommand(argumentos[1],col,row);
		} catch(NumberFormatException e){
			throw new CommandParseException((Messages.INVALID_POSITION + " (%s, %s)").formatted(argumentos[2], argumentos[3]), e);
		}
	}
	
	@Override
	public void execute(GameModel model, GameView view) throws CommandExecuteException {
		try {
		    model.addGameObject(plantName, position, false);
		}catch(GameException e) {
			throw new CommandExecuteException(e);
		}
		model.update();
		view.showGame();
	}
}
