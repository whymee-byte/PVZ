package pvz.control;

import pvz.control.exceptions.*;
import pvz.logic.GameModel;
import pvz.view.GameView;
import pvz.view.Messages;
import utils.Position;

public class AddPlantCheatCommand extends Command {
    private String plantName;
    private Position position;

    public AddPlantCheatCommand() {
        this.name=Messages.COMMAND_CHEAT_PLANT_NAME;
		this.shortcut=Messages.COMMAND_CHEAT_PLANT_SHORTCUT;
		this.details=Messages.COMMAND_CHEAT_PLANT_DETAILS;
		this.help= Messages.COMMAND_CHEAT_PLANT_HELP;
    }

    private AddPlantCheatCommand(String plantName, Position position) {
        this();
        this.plantName=plantName;
        this.position=position;
    }

    @Override
    public Command create(String[] words) throws CommandParseException {
        if(words.length!=4) {
            throw new CommandParseException(Messages.COMMAND_PARAMETERS_MISSING);
        }
        try {
            //quizas puede haber un error de row y col
            int col=Integer.parseInt(words[2]);
            int row=Integer.parseInt(words[3]);
            return new AddPlantCheatCommand(words[1],new Position(row,col));
        }catch(NumberFormatException e){
            throw new CommandParseException((Messages.INVALID_POSITION + " (%s, %s)").formatted(words[2], words[3]), e);
        }
    }

    @Override
    public void execute(GameModel model, GameView view) throws CommandExecuteException {
        try {
            model.addGameObject(plantName, position, true);
        }catch(GameException e) {
            throw new CommandExecuteException(e);
        }

		model.update();
		view.showGame();
    }
}
