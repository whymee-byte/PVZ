package pvz.logic.record;

import pvz.control.Level;
import pvz.control.exceptions.RecordException;

public abstract interface RecordsManager {
	public void saveRecord(Level level, int record) throws RecordException;
	public int getRecord(Level level) throws RecordException;
}
