package pvz.logic;

import utils.Position;
import pvz.control.Level;
import pvz.control.exceptions.GameException;
import pvz.control.exceptions.RecordException;
public interface GameModel {
	void reset();

	void reset(Level level, long seed);
	void update();
	void quit();
	public boolean hasGameFinished();
	public void addGameObject(String plantName, Position position,boolean cost)throws GameException;
	void addZombie(String name, Position position) throws GameException;
	public void catchObject(Position position)throws GameException;

	public String getLevel();
	public int getRecord();
}
