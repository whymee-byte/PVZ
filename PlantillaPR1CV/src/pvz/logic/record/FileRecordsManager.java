package pvz.logic.record;

import pvz.control.Level;
import pvz.control.exceptions.RecordException;
import pvz.view.Messages;

import java.io.File;
import java.util.Scanner;
import java.io.FileWriter;

public class FileRecordsManager implements RecordsManager {
	
	private static final String ARCHIVO = "record.txt";
	
	@Override
	public int getRecord(Level level) throws RecordException {
		try {
			Scanner scanner = new Scanner(new File(ARCHIVO));
			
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
			throw new RecordException(Messages.RECORD_FILE_NOT_FOUND);
		}
	}

	@Override
	public void saveRecord(Level level, int record) throws RecordException {
		try {
			Scanner scanner = new Scanner(new File(ARCHIVO));
			String archivo = level.name() + ":" + record + "\n";
			
			while(scanner.hasNextLine()) {
				String line = scanner.nextLine();
				String[] partes = line.split(":");
				
				if (!partes[0].equals(level.name())) {
					line = level.name() + ":" + record;
					archivo += line + "\n";
				}
			}
			
			scanner.close();
			
			FileWriter writer = new FileWriter(ARCHIVO);
			writer.write(archivo);
			writer.close();
			
		} catch (Exception e) {
			throw new RecordException(Messages.RECORD_FILE_NOT_FOUND);
		}
	}
}