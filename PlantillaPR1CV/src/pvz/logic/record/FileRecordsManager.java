package pvz.logic.record;

import pvz.control.Level;
import pvz.control.exceptions.RecordException;
import pvz.view.Messages;

import java.io.File;
import java.util.Scanner;
import java.io.FileWriter;

public class FileRecordsManager implements RecordsManager {
	
	private static final String ARCHIVO = "record.txt";
	
	private void checkCorrupted() throws RecordException {
		Scanner scanner;
		try {
			scanner = new Scanner(new File(ARCHIVO));
		} catch (Exception e) {
			throw new RecordException(Messages.RECORD_FILE_NOT_FOUND);
		}
		
		
		scanner.close();
	}
	
	@Override
	public int getRecord(Level level) throws RecordException {	
		try {
			checkCorrupted();
		} catch (Exception e) {
			throw e;
		}
		
		Scanner scanner;
		try {
			scanner = new Scanner(new File(ARCHIVO));
		} catch (Exception e) {
			throw new RecordException(Messages.RECORD_FILE_NOT_FOUND);
		}
		
		try {
			while (scanner.hasNextLine()) {
				String line = scanner.nextLine();
				String[] partes = line.split(":");
				
				if (partes[0].equals(level.name())) {
					scanner.close();
					return Integer.parseInt(partes[1]);
				}
			}
			
			scanner.close();
			return 0;
		} catch (Exception e) {
			throw new RecordException(Messages.RECORD_FILE_NOT_READABLE);
		}
	}

	@Override
	public void saveRecord(Level level, int record) throws RecordException {
		Scanner scanner;
		try {
			scanner = new Scanner(new File(ARCHIVO));
		} catch (Exception e) {
			throw new RecordException(Messages.RECORD_FILE_NOT_FOUND);
		}
		try {
			String archivo = level.name() + ":" + record + "\n";
			
			while(scanner.hasNextLine()) {
				String line = scanner.nextLine();
				String[] partes = line.split(":");
				
				if (!partes[0].equals(level.name())) {
					archivo += line + "\n";
				}
			}
			
			scanner.close();
			
			FileWriter writer = new FileWriter(ARCHIVO);
			writer.write(archivo);
			writer.close();
			
		} catch (Exception e) {
			throw new RecordException(Messages.RECORD_FILE_NOT_WRITABLE);
		}
	}
}