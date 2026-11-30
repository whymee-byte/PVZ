package pvz.logic;

import utils.Position;
import pvz.control.Level;
import pvz.control.exceptions.*;
public interface GameModel {
	void reset()throws RecordException;

	void reset(Level level, long seed)throws RecordException;
	void update();
	void quit();
	public boolean hasGameFinished();
	public void addGameObject(String plantName, Position position,boolean cost)throws GameException;
	void addZombie(String name, Position position) throws GameException;
	public void catchObject(Position position)throws GameException;

	public String getLevel();
	public int getRecord();
}
