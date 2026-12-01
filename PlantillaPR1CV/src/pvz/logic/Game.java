package pvz.logic;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Random;

import pvz.control.Level;
import pvz.control.exceptions.*;
import pvz.logic.actions.GameAction;
import pvz.logic.gameobjects.Plant;
import pvz.logic.gameobjects.PlantFactory;
import pvz.logic.record.FileRecordsManager;
import pvz.logic.record.RecordsManager;
import pvz.view.Messages;
import utils.Position;

public class Game implements GameStatus, GameWorld, GameModel {
	private static final int INITIAL_COINS = 50;
	private static final int SUN_VALUE = 10;
	private int score;
	private int record;
	private RecordsManager recordsManager;
	private boolean catchalreadyExecuted;
	private int cycles;
	private int coins;
	private int caughtSuns;
	private Long longSeed;
	private Random rand;
	private boolean playerQuit;
	private Level level;
	private ZombiesManager zombieManager;
	private SunManager sunManager;
	private GameObjectContainer container;
	private Deque<GameAction> actions;
	
	public Game(Long seed, Level level) throws RecordException {
		try {
			reset(level, seed);
		} catch(RecordException e) {
			throw e;
		}
	}
	
	public String positionToString(Position position) {
		return container.positionToString(position);
	}
	
	public boolean hasGameFinished() {
		if(playerQuits()) {
			return true;
		} else if(playerWins()) {
			return true;
		} else if (zombiesWin()){
			return true;
		}
		return false;
	}
	
	public boolean zombiesWin() {
		return zombieManager.doZombiesReachedTheHouse();
	}
	
	public boolean playerWins() {
		return zombieManager.allZombiesWereKilled();
	}
	
	public boolean playerQuits() {
		return playerQuit;
	}
	
	public void quit() {
		playerQuit=true;
	}
	
	public void update() {
		executePendingActions();
		zombieManager.addZombie();
		sunManager.update();
		container.update();
		//si hay un muerto extra, se apila dentro
		do {
			executePendingActions();
		} while (container.removeDead());
		catchalreadyExecuted=false;
		cycles++;
		
		try {
			if (score > record) {
				record = score;
				recordsManager.saveRecord(level, score);
			}
		} catch (RecordException e) {
			
		}
	}
	
	public int generatedSuns() {
		return sunManager.generatedSuns();
	}
	
	@Override
	public void pushAction(GameAction action) {
		actions.addLast(action);
	}

	private void executePendingActions() {
		while (!actions.isEmpty()) {
			actions.removeLast().execute(this);
		}
	}

	@Override
	public void addZombie(String name, Position position) throws GameException {
		zombieManager.addZombie(name, position);
	}
	
	public void reset() throws RecordException{
		try {
			reset(this.level,this.longSeed);
		} catch(RecordException e) {
			throw e;
		}
	}
	
	
	public void generateSuns() {
		sunManager.addSun();
	}
	
	private void buyWithCoins(int cost) {
		coins -= cost;
	}
	
	public void attackPlant(Position p,int damage) {
		container.attackPlant(p, damage, NUM_COLS);
	}
	
	public static Position newZombiePosition(int row) {
		return new Position(row, NUM_COLS);
	}

	public boolean isEmpty(Position p) {
		return container.isEmpty(p);
	}
	
	public int getCycles() {
		return cycles;
	}
	
	public int getCoins() {
		return coins;
	}
	
	public int getScore() {
		return score;
	}
	
	public void addScore(int amount) {
		score+=amount;
	}
	
	public int getRemainingZombies() {
		return zombieManager.getRemainingZombies();
	}
	
	@Override
	public void addGameObject(String plantName, Position position,boolean cheat) throws GameException {
	    if (!isInsideBoard(position) || !isEmpty(position)) {
	        throw new InvalidPositionException(position);
	    }

	    Plant plant = PlantFactory.spawnPlant(plantName, this, position);
	    if (plant == null ) {
	        throw new NotAvailableGameObjectException(plantName);
	    }
	    if(cheat) {
		    addGameObject(plant);
	    } else if( getCoins() < plant.getCost()) {
		    throw new NotEnoughSunCoinsException(Messages.NOT_ENOUGH_COINS);
	    } else {
	    	buyWithCoins(plant.getCost());
	    	addGameObject(plant);
	    }
	}

	public boolean addGameObject(GameObject object) {
		return container.add(object);
	}
	
	public boolean isInsideBoard(Position p) {
		if (p.column() < 0 || p.column() >= NUM_COLS || p.row() < 0 || p.row() >= NUM_ROWS) return false;
		return true;
	}
	
	public GameItem getGameItemInPosition(Position position) {
		return container.getGameItemInPosition(position);
	}

	@Override
	public void damagePlantAt(Position position, int damage) {
		container.attackZombie(position, damage);
	}

	@Override
	public void damageZombieAt(Position position, int damage,boolean porExplosion) {
		container.damageZombieAt(position, damage,porExplosion);
	}

	@Override
	public void reset(Level level, long seed) throws RecordException {
		this.recordsManager = new FileRecordsManager();
		try {
		this.record = recordsManager.getRecord(level);
		} catch (RecordException e) {
			throw e;
		}
		this.level=level;
		this.longSeed=seed;
		this.score=0;
		this.cycles=0;
		this.coins=INITIAL_COINS;
		this.caughtSuns = 0;
		this.playerQuit=false;
		this.rand=new Random(seed);
		this.container=new GameObjectContainer();
		this.actions = new ArrayDeque<>();
		this.zombieManager=new ZombiesManager(this,level,rand);
		this.sunManager=new SunManager(rand,this);
		this.catchalreadyExecuted=false;
	}
	
	public void zombieDied() {
		zombieManager.zombieDied();
	}
	
	public boolean hasObjectInColumn(int col) {
		return container.hasObjectInColumn(col);
	}
	
	@Override
	public void catchObject(Position position) throws GameException {
		if (!isInsideBoard(position)) {
			throw new InvalidPositionException(position);
		}
		if (catchalreadyExecuted) {
			throw new NotCatchablePositionException("You already caught a SUN (*) this turn");
		}
		int caught = container.catchObject(position);
		if (caught == 0) {
			throw new NotCatchablePositionException(
					Messages.NO_CATCHABLE_IN_POSITION.formatted(position.column(), position.row()));
		}
		catchalreadyExecuted = true;
		caughtSuns += caught;
	}
	
	public int getCaughtSuns() {
		return caughtSuns;
	}
	
	public void collectSuns() {
		coins += SUN_VALUE;
	}
	
	public String getLevel() {
		return level.name();
	}
	
	public int getRecord() {
		return record;
	}
}
